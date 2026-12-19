package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalView
import java.util.Locale

class DhikrSpeaker(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isReady = false
    var activeDhikrId by mutableStateOf<String?>(null)
        private set

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val engine = tts ?: return
            val arRes = engine.setLanguage(Locale("ar"))
            isReady = arRes != TextToSpeech.LANG_MISSING_DATA &&
                arRes != TextToSpeech.LANG_NOT_SUPPORTED
            if (!isReady) {
                // Fallback to device default locale if Arabic TTS pack is absent
                val defRes = engine.setLanguage(Locale.getDefault())
                isReady = defRes != TextToSpeech.LANG_MISSING_DATA &&
                    defRes != TextToSpeech.LANG_NOT_SUPPORTED
            }
            engine.setSpeechRate(0.92f)
            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    activeDhikrId = utteranceId
                }

                override fun onDone(utteranceId: String?) {
                    if (activeDhikrId == utteranceId) activeDhikrId = null
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    if (activeDhikrId == utteranceId) activeDhikrId = null
                }
            })
        }
    }

    fun toggleSpeak(dhikrId: String, text: String, onUnavailable: () -> Unit) {
        val engine = tts
        if (!isReady || engine == null) {
            onUnavailable()
            return
        }
        if (activeDhikrId == dhikrId) {
            stop()
            return
        }
        activeDhikrId = dhikrId
        val result = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, dhikrId)
        if (result == TextToSpeech.ERROR) {
            activeDhikrId = null
            onUnavailable()
        }
    }

    fun stop() {
        tts?.stop()
        activeDhikrId = null
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        activeDhikrId = null
    }
}

@Composable
fun rememberDhikrSpeaker(context: Context): DhikrSpeaker {
    val speaker = remember(context.applicationContext) { DhikrSpeaker(context) }
    DisposableEffect(speaker) {
        onDispose { speaker.release() }
    }
    return speaker
}

@Composable
fun KeepScreenOnEffect(enabled: Boolean) {
    val view = LocalView.current
    DisposableEffect(view, enabled) {
        val prev = view.keepScreenOn
        view.keepScreenOn = enabled
        onDispose {
            view.keepScreenOn = prev
        }
    }
}
