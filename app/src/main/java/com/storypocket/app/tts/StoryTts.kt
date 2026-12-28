package com.storypocket.app.tts

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import java.util.Locale
import java.util.concurrent.atomic.AtomicLong

/**
 * 朗读失败的原因，界面据此给家长明确提示，而不是静默无声。
 */
enum class TtsError {
    /** 这台设备没有中文语音数据。 */
    CHINESE_DATA_MISSING,
    /** 这台设备没有英文语音数据。 */
    ENGLISH_DATA_MISSING,
    /** 系统朗读引擎初始化失败。 */
    ENGINE_INIT_FAILED,
    /** 朗读中途出错（引擎回调 onError，或 speak() 返回 ERROR）。 */
    SPEAK_FAILED
}

/** 解析后的单条播报标识（区分整页朗读与点读热点，以及所属会话 ID 和分句下标）。 */
internal data class ParsedUtterance(
    val isPage: Boolean,
    val sessionId: Long,
    val index: Int
)

/**
 * 朗读：Android 系统 TextToSpeech，zh-CN / en-US，离线优先。
 *
 * 针对真机“读几秒就断/一页没读完”的加固策略：
 * 1. 按句子切分进 QUEUE_ADD 短句队列，清理……/——等容易引发部分引擎切片卡死的符号；
 * 2. 优先选择无需联网（!isNetworkConnectionRequired）的本地离线音色，并传 networkTts=false；
 * 3. 会话级递增 sessionId 屏蔽历史 stop() 残留回调，避免错把刚开播的新朗读置停；
 * 4. 仅在语言或引擎变化时调用 setLanguage/setVoice，避免频繁重置合成通道；
 * 5. 重写 onStop + 申请 AudioFocus + 遇瞬态服务中断自动重建引擎从断点分句恢复；
 * 6. 所有界面回调统一派发回主线程，消除 Binder 线程竞态。
 */
class StoryTts(context: Context) {

    companion object {
        private const val PREFIX_PAGE = "page"
        private const val PREFIX_HOTSPOT = "hotspot"
        private const val MAX_CHUNK_CHARS = 75
        private const val SOFT_SPLIT_MIN_CHARS = 24

        private val SENTENCE_ENDINGS = charArrayOf('。', '！', '？', '!', '?', '；', ';', '\n')
        private val CLAUSE_PAUSES = charArrayOf('，', ',', '、', '：', ':')

        /** 将整页文本规范化并按句子拆成短句列表，降低长文本单次合成超时截断风险。 */
        internal fun splitSentencesForTts(raw: String): List<String> {
            val normalized = raw
                .replace("……", "，")
                .replace("...", "，")
                .replace("——", "，")
                .replace("—", "，")
                .replace("“", "")
                .replace("”", "")
                .replace("「", "")
                .replace("」", "")
                .trim()
            if (normalized.isEmpty()) return emptyList()

            val result = mutableListOf<String>()
            val sb = StringBuilder()
            for (i in normalized.indices) {
                val ch = normalized[i]
                sb.append(ch)
                val isDecimalDot = ch == '.' &&
                    i > 0 && i < normalized.lastIndex &&
                    normalized[i - 1].isDigit() && normalized[i + 1].isDigit()
                val isSentenceEnd = (ch in SENTENCE_ENDINGS) || (ch == '.' && !isDecimalDot)
                if (isSentenceEnd) {
                    appendChunkOrSplitLong(sb.toString(), result)
                    sb.setLength(0)
                }
            }
            if (sb.isNotEmpty()) {
                appendChunkOrSplitLong(sb.toString(), result)
            }

            if (result.isEmpty() && normalized.any { it.isLetterOrDigit() }) {
                return listOf(normalized)
            }
            return result
        }

        private fun appendChunkOrSplitLong(chunk: String, out: MutableList<String>) {
            val trimmed = chunk.trim()
            if (!trimmed.any { it.isLetterOrDigit() }) return
            if (trimmed.length <= MAX_CHUNK_CHARS) {
                out += trimmed
                return
            }
            // 超长句按逗号二次拆分，保证每条进队文本都在 2~5 秒可读完
            val part = StringBuilder()
            for (ch in trimmed) {
                part.append(ch)
                if (ch in CLAUSE_PAUSES && part.length >= SOFT_SPLIT_MIN_CHARS) {
                    val piece = part.toString().trim()
                    if (piece.any { it.isLetterOrDigit() }) out += piece
                    part.setLength(0)
                }
            }
            val tail = part.toString().trim()
            if (tail.any { it.isLetterOrDigit() }) out += tail
        }

        internal fun formatUtteranceId(isPage: Boolean, sessionId: Long, index: Int): String {
            val prefix = if (isPage) PREFIX_PAGE else PREFIX_HOTSPOT
            return "$prefix:$sessionId:$index"
        }

        internal fun parseUtteranceId(utteranceId: String?): ParsedUtterance? {
            if (utteranceId.isNullOrBlank()) return null
            val parts = utteranceId.split(':')
            if (parts.size != 3) return null
            val isPage = when (parts[0]) {
                PREFIX_PAGE -> true
                PREFIX_HOTSPOT -> false
                else -> return null
            }
            val sessionId = parts[1].toLongOrNull() ?: return null
            val index = parts[2].toIntOrNull() ?: return null
            return ParsedUtterance(isPage, sessionId, index)
        }
    }

    private data class SpeakChunk(
        val text: String,
        val language: ReadLanguage
    )

    private data class SpeakSession(
        val sessionId: Long,
        val isPage: Boolean,
        val chunks: List<SpeakChunk>,
        val voice: VoicePreset,
        var nextIndex: Int = 0,
        var retryCount: Int = 0
    )

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val audioManager = appContext.getSystemService(AudioManager::class.java)
    private val speechAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
        .build()

    private val stateLock = Any()
    private val sessionSeq = AtomicLong(0L)
    private var tts: TextToSpeech? = null
    private var ready = false
    private var initFailed = false
    private var isShutDown = false
    private var currentLanguage: ReadLanguage? = null
    private var activeSession: SpeakSession? = null
    private var pendingSession: SpeakSession? = null
    private var audioFocusRequest: AudioFocusRequest? = null

    @Volatile private var onDone: ((Boolean) -> Unit)? = null
    @Volatile private var onInterrupted: (() -> Unit)? = null
    @Volatile private var onError: ((TtsError, String?) -> Unit)? = null

    private val focusChangeListener = AudioManager.OnAudioFocusChangeListener { change ->
        when (change) {
            AudioManager.AUDIOFOCUS_LOSS,
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> {
                // 被来电/其它音视频彻底抢占焦点时，停播并同步通知界面重置按钮状态
                val hadActive = synchronized(stateLock) {
                    val active = activeSession != null || pendingSession != null
                    activeSession = null
                    pendingSession = null
                    active
                }
                if (hadActive) {
                    runCatching { tts?.stop() }
                    abandonAudioFocus()
                    mainHandler.post { onInterrupted?.invoke() }
                }
            }
            // AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK 允许轻声继续，不被短提示音掐断
        }
    }

    init {
        createEngine()
    }

    private fun createEngine() {
        val created = TextToSpeech(appContext) { status ->
            val sessionToPlay: SpeakSession?
            val notifyFailure: Boolean
            synchronized(stateLock) {
                if (isShutDown) return@TextToSpeech
                ready = status == TextToSpeech.SUCCESS
                currentLanguage = null
                if (ready) {
                    initFailed = false
                    sessionToPlay = pendingSession
                    pendingSession = null
                    notifyFailure = false
                } else {
                    initFailed = true
                    sessionToPlay = null
                    pendingSession = null
                    activeSession = null
                    notifyFailure = true
                }
            }
            if (ready) {
                runCatching { tts?.setAudioAttributes(speechAttributes) }
                sessionToPlay?.let { playSessionFrom(it, it.nextIndex) }
            } else if (notifyFailure) {
                abandonAudioFocus()
                val errDetail = "init_status=$status"
                mainHandler.post { onError?.invoke(TtsError.ENGINE_INIT_FAILED, errDetail) }
            }
        }
        created.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit

            override fun onDone(utteranceId: String?) {
                val parsed = parseUtteranceId(utteranceId) ?: return
                var completedPage: Boolean? = null
                synchronized(stateLock) {
                    val session = activeSession ?: return
                    if (session.sessionId != parsed.sessionId) return
                    session.nextIndex = parsed.index + 1
                    if (parsed.index >= session.chunks.lastIndex) {
                        activeSession = null
                        completedPage = session.isPage
                    }
                }
                val isPageDone = completedPage ?: return
                abandonAudioFocus()
                mainHandler.post { onDone?.invoke(isPageDone) }
            }

            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                val parsed = parseUtteranceId(utteranceId)
                val shouldNotify = synchronized(stateLock) {
                    val session = activeSession ?: return@synchronized false
                    if (parsed != null && parsed.sessionId != session.sessionId) {
                        return@synchronized false
                    }
                    // 只有非本类主动 stop() 清理的意外中断才会命中此处
                    activeSession = null
                    true
                }
                if (shouldNotify) {
                    abandonAudioFocus()
                    mainHandler.post { onInterrupted?.invoke() }
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                handleEngineError(utteranceId, errorCode)
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                handleEngineError(utteranceId, TextToSpeech.ERROR)
            }
        })
        synchronized(stateLock) {
            tts = created
        }
    }

    private fun handleEngineError(utteranceId: String?, errorCode: Int) {
        val parsed = parseUtteranceId(utteranceId)
        val resumeSession: SpeakSession?
        val failImmediately: Boolean
        synchronized(stateLock) {
            val session = activeSession ?: return
            if (parsed != null && parsed.sessionId != session.sessionId) return
            val failedIndex = parsed?.index ?: session.nextIndex
            if (session.retryCount < 1 && failedIndex in session.chunks.indices) {
                // 常见于系统后台回收 TTS 服务或短句合成偶发掉线：重建引擎并从失败分句起续播一次
                session.retryCount += 1
                session.nextIndex = failedIndex
                activeSession = null
                pendingSession = session
                ready = false
                resumeSession = session
                failImmediately = false
            } else {
                activeSession = null
                resumeSession = null
                failImmediately = true
            }
        }
        if (resumeSession != null) {
            mainHandler.post { recreateEngineForRecovery() }
        } else if (failImmediately) {
            abandonAudioFocus()
            val detail = "engine=${runCatching { tts?.defaultEngine }.getOrNull() ?: "system"}, code=$errorCode"
            mainHandler.post { onError?.invoke(TtsError.SPEAK_FAILED, detail) }
        }
    }

    private fun recreateEngineForRecovery() {
        val oldEngine = synchronized(stateLock) {
            if (isShutDown) return
            val prev = tts
            tts = null
            ready = false
            currentLanguage = null
            prev
        }
        runCatching {
            oldEngine?.stop()
            oldEngine?.shutdown()
        }
        createEngine()
    }

    /** 整页全部句段播完后回调；参数表示是否为整页朗读（false 为点读热点）。 */
    fun setOnDoneListener(listener: ((Boolean) -> Unit)?) {
        onDone = listener
    }

    /** 系统或音频焦点意外中断当前朗读时回调（用于同步重置播放按钮状态）。 */
    fun setOnInterruptedListener(listener: (() -> Unit)?) {
        onInterrupted = listener
    }

    fun setOnErrorListener(listener: ((TtsError, String?) -> Unit)?) {
        onError = listener
    }

    /**
     * 朗读整页文本（内部按句切分并顺序进队）。
     * @return true 表示已开始朗读或已排队等待初始化完成；false 表示无法播报。
     */
    fun speak(text: String, language: ReadLanguage, voice: VoicePreset): Boolean {
        val sentences = splitSentencesForTts(text)
        if (sentences.isEmpty()) return false
        val session = SpeakSession(
            sessionId = sessionSeq.incrementAndGet(),
            isPage = true,
            chunks = sentences.map { SpeakChunk(it, language) },
            voice = voice
        )
        return enqueueOrPlay(session)
    }

    /**
     * 双语点读热点：先按主语言播报，再按第二语种顺序接续。
     */
    fun speakBilingual(
        primaryText: String,
        primaryLanguage: ReadLanguage,
        secondaryText: String,
        secondaryLanguage: ReadLanguage,
        voice: VoicePreset
    ): Boolean {
        val chunks = buildList {
            splitSentencesForTts(primaryText).forEach { add(SpeakChunk(it, primaryLanguage)) }
            splitSentencesForTts(secondaryText).forEach { add(SpeakChunk(it, secondaryLanguage)) }
        }
        if (chunks.isEmpty()) return false
        val session = SpeakSession(
            sessionId = sessionSeq.incrementAndGet(),
            isPage = false,
            chunks = chunks,
            voice = voice
        )
        return enqueueOrPlay(session)
    }

    private fun enqueueOrPlay(session: SpeakSession): Boolean {
        var shouldRecreate = false
        synchronized(stateLock) {
            if (isShutDown) return false
            // 先清空旧会话引用，确保接下来 engine.stop() 产生的异步 onStop 回调会被过滤
            activeSession = null
            if (initFailed) {
                // 若此前初始化失败，允许在用户主动再次点击播放时尝试重连一次
                initFailed = false
                ready = false
                pendingSession = session
                shouldRecreate = true
            } else if (!ready || tts == null) {
                pendingSession = session
                return true
            }
        }
        if (shouldRecreate) {
            recreateEngineForRecovery()
            return true
        }
        return playSessionFrom(session, 0)
    }

    private fun selectLanguageIfNeeded(engine: TextToSpeech, language: ReadLanguage): Pair<Boolean, Boolean> {
        // 返回 Pair(语言是否可用, 是否使用的是离线本地音色)
        val candidateLocales = when (language) {
            ReadLanguage.CHINESE -> listOf(Locale.CHINA, Locale.SIMPLIFIED_CHINESE, Locale.CHINESE)
            ReadLanguage.ENGLISH -> listOf(Locale.US, Locale.ENGLISH)
        }

        // 优先从系统已安装的语音包中挑出无需联网的本地语音，避免弱网/无网环境云端合成读几秒就断
        val offlineVoice = findBestOfflineVoice(engine, candidateLocales)
        if (offlineVoice != null) {
            if (currentLanguage != language || engine.voice?.name != offlineVoice.name) {
                if (engine.setVoice(offlineVoice) >= TextToSpeech.LANG_AVAILABLE) {
                    currentLanguage = language
                    return true to true
                }
            } else {
                return true to true
            }
        }

        if (currentLanguage == language) {
            val isOffline = engine.voice?.isNetworkConnectionRequired != true
            return true to isOffline
        }

        for (locale in candidateLocales) {
            if (engine.setLanguage(locale) >= TextToSpeech.LANG_AVAILABLE) {
                currentLanguage = language
                val isOffline = engine.voice?.isNetworkConnectionRequired != true
                return true to isOffline
            }
        }
        return false to false
    }

    private fun findBestOfflineVoice(engine: TextToSpeech, locales: List<Locale>): Voice? {
        val voices = runCatching { engine.voices }.getOrNull() ?: return null
        val targetLang = locales.first().language
        val candidates = voices.filter { voice ->
            voice.locale != null &&
                voice.locale.language == targetLang &&
                !voice.isNetworkConnectionRequired &&
                TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in voice.features
        }
        if (candidates.isEmpty()) return null
        // 优先完全匹配地区（如 zh_CN / en_US），再按音质排序
        val preferredCountries = locales.mapNotNull { it.country.takeIf(String::isNotEmpty) }
        return candidates.maxWithOrNull(
            compareBy<Voice>(
                { preferredCountries.indexOf(it.locale.country).let { idx -> if (idx >= 0) 10 - idx else 0 } },
                { it.quality }
            )
        )
    }

    private fun requestAudioFocus(): Boolean {
        val am = audioManager ?: return true
        val req = synchronized(stateLock) {
            audioFocusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                .setAudioAttributes(speechAttributes)
                .setWillPauseWhenDucked(false)
                .setOnAudioFocusChangeListener(focusChangeListener, mainHandler)
                .build()
                .also { audioFocusRequest = it }
        }
        return am.requestAudioFocus(req) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
    }

    private fun abandonAudioFocus() {
        val am = audioManager ?: return
        val req = synchronized(stateLock) { audioFocusRequest } ?: return
        runCatching { am.abandonAudioFocusRequest(req) }
    }

    private fun playSessionFrom(session: SpeakSession, startIndex: Int): Boolean {
        val engine = synchronized(stateLock) { tts } ?: return false
        if (startIndex !in session.chunks.indices) return false

        // 先占位新会话，避免 engine.stop() 遗留回调误触发
        synchronized(stateLock) {
            activeSession = session
        }
        engine.stop()

        if (!requestAudioFocus()) {
            synchronized(stateLock) {
                if (activeSession?.sessionId == session.sessionId) activeSession = null
            }
            mainHandler.post { onInterrupted?.invoke() }
            return false
        }

        val primaryLang = session.chunks[startIndex].language
        val (primaryOk, _) = selectLanguageIfNeeded(engine, primaryLang)
        if (!primaryOk) {
            synchronized(stateLock) {
                if (activeSession?.sessionId == session.sessionId) activeSession = null
            }
            abandonAudioFocus()
            val err = if (primaryLang == ReadLanguage.CHINESE) {
                TtsError.CHINESE_DATA_MISSING
            } else {
                TtsError.ENGLISH_DATA_MISSING
            }
            mainHandler.post { onError?.invoke(err, null) }
            return false
        }

        engine.setPitch(session.voice.pitch)
        engine.setSpeechRate(session.voice.rate)

        var lastQueuedLang = primaryLang
        var anyEnqueued = false

        for (i in startIndex until session.chunks.size) {
            val chunk = session.chunks[i]
            if (chunk.language != lastQueuedLang) {
                val (langOk, _) = selectLanguageIfNeeded(engine, chunk.language)
                if (!langOk) {
                    // 双语点读第二语种缺失时优雅跳过，主语种正常完成
                    if (!session.isPage) break
                    continue
                }
                lastQueuedLang = chunk.language
                engine.setPitch(session.voice.pitch)
                engine.setSpeechRate(session.voice.rate)
            }

            val queueMode = if (!anyEnqueued) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val uttId = formatUtteranceId(session.isPage, session.sessionId, i)
            val result = engine.speak(chunk.text, queueMode, null, uttId)
            if (result != TextToSpeech.SUCCESS) {
                if (!anyEnqueued) {
                    synchronized(stateLock) {
                        if (activeSession?.sessionId == session.sessionId) activeSession = null
                    }
                    abandonAudioFocus()
                    val detail = "engine=${runCatching { engine.defaultEngine }.getOrNull() ?: "system"}, speak=$result"
                    mainHandler.post { onError?.invoke(TtsError.SPEAK_FAILED, detail) }
                    return false
                }
                break
            }
            anyEnqueued = true
        }
        return anyEnqueued
    }

    fun stop() {
        synchronized(stateLock) {
            pendingSession = null
            activeSession = null
        }
        runCatching { tts?.stop() }
        abandonAudioFocus()
    }

    fun shutdown() {
        val engineToClose = synchronized(stateLock) {
            isShutDown = true
            pendingSession = null
            activeSession = null
            ready = false
            val current = tts
            tts = null
            current
        }
        onDone = null
        onInterrupted = null
        onError = null
        runCatching {
            engineToClose?.stop()
            engineToClose?.shutdown()
        }
        abandonAudioFocus()
    }
}
