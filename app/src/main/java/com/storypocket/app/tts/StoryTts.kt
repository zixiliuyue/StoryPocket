package com.storypocket.app.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import java.util.Locale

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

/**
 * 朗读：Android 系统 TextToSpeech，zh-CN / en-US。
 * 语音全部是离线预设（pitch / rate），不联网。
 * 翻页或退出阅读器时必须调用 [stop]，见 ReaderScreen。
 *
 * 并发与生命周期约定：
 * - TTS 回调发生在系统 Binder 后台线程，因此状态位与待播队列通过锁同步；
 * - 区分整页朗读（storypocket-page）与点读热点（storypocket-hotspot），
 *   点读热点支持先读主语种再衔接第二语种，互不混读吞字。
 */
class StoryTts(context: Context) {

    companion object {
        const val UTTERANCE_PAGE = "storypocket-page"
        const val UTTERANCE_HOTSPOT_PRIMARY = "storypocket-hotspot-1"
        const val UTTERANCE_HOTSPOT_SECONDARY = "storypocket-hotspot-2"
    }

    private val stateLock = Any()
    private var tts: TextToSpeech? = null
    @Volatile private var ready = false
    @Volatile private var initFailed = false
    @Volatile private var onDone: ((String?) -> Unit)? = null
    @Volatile private var onError: ((TtsError) -> Unit)? = null
    /** 初始化完成前收到的朗读请求：只保留最新一次（等同 QUEUE_FLUSH 的语义）。 */
    private var pending: PendingSpeak? = null

    private data class PendingSpeak(
        val text: String,
        val language: ReadLanguage,
        val voice: VoicePreset,
        val secondaryText: String? = null,
        val secondaryLanguage: ReadLanguage? = null
    )

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            val queued = synchronized(stateLock) {
                ready = status == TextToSpeech.SUCCESS
                if (ready) {
                    val req = pending
                    pending = null
                    req
                } else {
                    initFailed = true
                    pending = null
                    null
                }
            }
            if (ready) {
                queued?.let { playNow(it) }
            } else {
                onError?.invoke(TtsError.ENGINE_INIT_FAILED)
            }
        }
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) {
                onDone?.invoke(utteranceId)
            }
            /**
             * 现行回调（API 21+，minSdk 26 全覆盖）：系统实际走的就是这个重载，
             * 朗读中途出错时在这里收到 errorCode。
             * 两个重载各走各的入口、互不调用，避免同一错误回调两次。
             */
            override fun onError(utteranceId: String?, errorCode: Int) {
                onError?.invoke(TtsError.SPEAK_FAILED)
            }
            /**
             * 已废弃的 onError(String) 是 UtteranceProgressListener 的抽象方法，
             * 不实现它子类无法编译，所以只能保留；但它在 API 21+ 的系统上
             * 不再是真正的错误入口（系统改走 onError(String, int)），
             * 这里只作兜底，同样转给 onError 监听器。
             */
            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                onError?.invoke(TtsError.SPEAK_FAILED)
            }
        })
    }

    /** 监听单次朗读结束，参数为 utteranceId，便于界面区分整页朗读与点读结束。 */
    fun setOnDoneListener(listener: ((String?) -> Unit)?) {
        onDone = listener
    }

    fun setOnErrorListener(listener: ((TtsError) -> Unit)?) {
        onError = listener
    }

    /**
     * 朗读一页。language 决定用中文还是英文发音，voice 决定音调语速。
     * @return true：已开始朗读，或已排队等初始化完成后自动播放；
     *         false：朗读失败（原因同时经 onError 回调通知界面）。
     */
    fun speak(text: String, language: ReadLanguage, voice: VoicePreset): Boolean {
        if (text.isBlank()) return false
        val request = PendingSpeak(text = text, language = language, voice = voice)
        return enqueueOrPlay(request)
    }

    /**
     * 双语点读热点：先按主语言播报，若设备也装有第二语言数据包，则接续播报第二语言；
     * 若缺少第二语言数据包则安静略过第二句，保证主语言点读不报错、不哑火。
     */
    fun speakBilingual(
        primaryText: String,
        primaryLanguage: ReadLanguage,
        secondaryText: String,
        secondaryLanguage: ReadLanguage,
        voice: VoicePreset
    ): Boolean {
        if (primaryText.isBlank()) return false
        val request = PendingSpeak(
            text = primaryText,
            language = primaryLanguage,
            voice = voice,
            secondaryText = secondaryText.takeIf { it.isNotBlank() },
            secondaryLanguage = secondaryLanguage
        )
        return enqueueOrPlay(request)
    }

    private fun enqueueOrPlay(request: PendingSpeak): Boolean {
        if (tts == null) return false
        synchronized(stateLock) {
            if (initFailed) {
                onError?.invoke(TtsError.ENGINE_INIT_FAILED)
                return false
            }
            if (!ready) {
                // 初始化还没完成：先排队，别静默丢掉这次朗读。
                pending = request
                return true
            }
        }
        return playNow(request)
    }

    private fun selectLanguage(engine: TextToSpeech, language: ReadLanguage): Boolean {
        // 中文缺数据时依次换写法重试；英文同理。模拟器上常没有任何中文
        // 语音数据，只试 Locale.CHINESE 一种很可能直接无声失败。
        val locales = when (language) {
            ReadLanguage.CHINESE ->
                listOf(Locale.CHINA, Locale.SIMPLIFIED_CHINESE, Locale.CHINESE)
            ReadLanguage.ENGLISH ->
                listOf(Locale.US, Locale.ENGLISH)
        }
        return locales.any { engine.setLanguage(it) >= TextToSpeech.LANG_AVAILABLE }
    }

    /** 真正执行一次朗读（单语或双语接续）：选出可用 locale 并播出；主语言失败时回调报错。 */
    private fun playNow(request: PendingSpeak): Boolean {
        val engine = tts ?: return false
        engine.stop()
        if (!selectLanguage(engine, request.language)) {
            onError?.invoke(
                if (request.language == ReadLanguage.CHINESE) TtsError.CHINESE_DATA_MISSING
                else TtsError.ENGLISH_DATA_MISSING
            )
            return false
        }
        engine.setPitch(request.voice.pitch)
        engine.setSpeechRate(request.voice.rate)
        val primaryUtteranceId =
            if (request.secondaryText != null) UTTERANCE_HOTSPOT_PRIMARY else UTTERANCE_PAGE
        val result = engine.speak(
            request.text, TextToSpeech.QUEUE_FLUSH, null, primaryUtteranceId
        )
        if (result != TextToSpeech.SUCCESS) {
            onError?.invoke(TtsError.SPEAK_FAILED)
            return false
        }

        // 若是双语点读，在第二语种可用时用 QUEUE_ADD 接续播报，不打断第一句
        val secText = request.secondaryText
        val secLang = request.secondaryLanguage
        if (secText != null && secLang != null && selectLanguage(engine, secLang)) {
            engine.setPitch(request.voice.pitch)
            engine.setSpeechRate(request.voice.rate)
            engine.speak(secText, TextToSpeech.QUEUE_ADD, null, UTTERANCE_HOTSPOT_SECONDARY)
        }
        return true
    }

    fun stop() {
        synchronized(stateLock) {
            // 还在排队没播的请求也一并取消，否则初始化完成后会突然出声。
            pending = null
        }
        tts?.stop()
    }

    fun shutdown() {
        synchronized(stateLock) {
            pending = null
            ready = false
        }
        onDone = null
        onError = null
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
