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
 * 失败不再静默丢弃：
 * - 初始化未完成时朗读请求先排队（只留最新一次），初始化成功后自动播放；
 * - setLanguage 的返回值会检查，中文缺数据时依次试
 *   Locale.CHINA / Locale.SIMPLIFIED_CHINESE / Locale.CHINESE，
 *   都不可用就通过 [setOnErrorListener] 告诉界面，而不是无声；
 * - 朗读中途出错走新版 onError(String, int)，不再依赖已废弃的回调。
 */
class StoryTts(context: Context) {

    private var tts: TextToSpeech? = null
    private var ready = false
    private var initFailed = false
    private var onDone: (() -> Unit)? = null
    private var onError: ((TtsError) -> Unit)? = null
    /** 初始化完成前收到的朗读请求：只保留最新一次（等同 QUEUE_FLUSH 的语义）。 */
    private var pending: PendingSpeak? = null

    private data class PendingSpeak(
        val text: String,
        val language: ReadLanguage,
        val voice: VoicePreset
    )

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (ready) {
                // 初始化完成：把排队等候的那次朗读自动播出来。
                pending?.let { playNow(it) }
                pending = null
            } else {
                initFailed = true
                pending = null
                onError?.invoke(TtsError.ENGINE_INIT_FAILED)
            }
        }
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) { onDone?.invoke() }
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

    fun setOnDoneListener(listener: (() -> Unit)?) {
        onDone = listener
    }

    fun setOnErrorListener(listener: ((TtsError) -> Unit)?) {
        onError = listener
    }

    /**
     * 朗读一页。language 决定用中文还是英文发音，voice 决定音调语速。
     * @return true：已开始朗读，或已排队等初始化完成后自动播放；
     *         false：朗读失败（原因同时经 onError 回调通知界面），
     *         包括语言数据缺失、引擎初始化失败、speak() 返回 ERROR。
     *         空文本返回 false，不报错（无声是正常的）。
     */
    fun speak(text: String, language: ReadLanguage, voice: VoicePreset): Boolean {
        if (text.isBlank()) return false
        if (tts == null) return false
        if (initFailed) {
            onError?.invoke(TtsError.ENGINE_INIT_FAILED)
            return false
        }
        if (!ready) {
            // 初始化还没完成：先排队，别静默丢掉这次朗读。
            pending = PendingSpeak(text, language, voice)
            return true
        }
        return playNow(PendingSpeak(text, language, voice))
    }

    /** 真正执行一次朗读：选出可用的语言 locale，播出；失败时回调报错。 */
    private fun playNow(request: PendingSpeak): Boolean {
        val engine = tts ?: return false
        engine.stop()
        // 中文缺数据时依次换写法重试；英文同理。模拟器上常没有任何中文
        // 语音数据，只试 Locale.CHINESE 一种很可能直接无声失败。
        val locales = when (request.language) {
            ReadLanguage.CHINESE ->
                listOf(Locale.CHINA, Locale.SIMPLIFIED_CHINESE, Locale.CHINESE)
            ReadLanguage.ENGLISH ->
                listOf(Locale.US, Locale.ENGLISH)
        }
        var languageOk = false
        for (locale in locales) {
            // setLanguage 返回值 >= LANG_AVAILABLE 才真正可用；
            // LANG_MISSING_DATA / LANG_NOT_SUPPORTED 说明设备没有该语言数据。
            if (engine.setLanguage(locale) >= TextToSpeech.LANG_AVAILABLE) {
                languageOk = true
                break
            }
        }
        if (!languageOk) {
            onError?.invoke(
                if (request.language == ReadLanguage.CHINESE) TtsError.CHINESE_DATA_MISSING
                else TtsError.ENGLISH_DATA_MISSING
            )
            return false
        }
        engine.setPitch(request.voice.pitch)
        engine.setSpeechRate(request.voice.rate)
        val result = engine.speak(
            request.text, TextToSpeech.QUEUE_FLUSH, null, "storypocket-page"
        )
        if (result != TextToSpeech.SUCCESS) {
            onError?.invoke(TtsError.SPEAK_FAILED)
            return false
        }
        return true
    }

    fun stop() {
        // 还在排队没播的请求也一并取消，否则初始化完成后会突然出声。
        pending = null
        tts?.stop()
    }

    fun shutdown() {
        pending = null
        tts?.stop()
        tts?.shutdown()
        tts = null
        ready = false
    }
}
