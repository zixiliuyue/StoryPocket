package com.storypocket.app.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import java.util.Locale

/**
 * 朗读：Android 系统 TextToSpeech，zh-CN / en-US。
 * 语音全部是离线预设（pitch / rate），不联网。
 * 翻页或退出阅读器时必须调用 [stop]，见 ReaderScreen。
 */
class StoryTts(context: Context) {

    private var tts: TextToSpeech? = null
    private var ready = false
    private var onDone: (() -> Unit)? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ready = status == TextToSpeech.SUCCESS
        }
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) { onDone?.invoke() }
            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) { onDone?.invoke() }
        })
    }

    fun setOnDoneListener(listener: (() -> Unit)?) {
        onDone = listener
    }

    /** 朗读一页。language 决定用中文还是英文发音，voice 决定音调语速。 */
    fun speak(text: String, language: ReadLanguage, voice: VoicePreset) {
        val engine = tts ?: return
        if (!ready) return
        engine.stop()
        val locale = when (language) {
            ReadLanguage.CHINESE -> Locale.CHINESE
            ReadLanguage.ENGLISH -> Locale.US
        }
        // 若设备没有对应语言数据，setLanguage 会返回 LANG_MISSING_DATA，
        // 此时仍用默认语言朗读，不崩溃。
        engine.language = locale
        engine.setPitch(voice.pitch)
        engine.setSpeechRate(voice.rate)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "storypocket-page")
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
