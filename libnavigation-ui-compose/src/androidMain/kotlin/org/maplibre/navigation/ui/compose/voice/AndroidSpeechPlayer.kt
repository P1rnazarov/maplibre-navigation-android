package org.maplibre.navigation.ui.compose.voice

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * Реализация [SpeechPlayer] на Android через [TextToSpeech].
 * Порт `AndroidSpeechPlayer` из View-модуля.
 */
class AndroidSpeechPlayer(
    context: Context,
    language: String = "en-US",
) : SpeechPlayer {

    private var ready = false
    private var muted = false
    private lateinit var tts: TextToSpeech

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = Locale.forLanguageTag(language)
                if (tts.isLanguageAvailable(locale) >= TextToSpeech.LANG_AVAILABLE) {
                    tts.language = locale
                }
                ready = true
            }
        }
    }

    override fun play(announcement: String) {
        if (muted || !ready) return
        tts.speak(announcement, TextToSpeech.QUEUE_FLUSH, null, UTTERANCE_ID)
    }

    override fun setMuted(muted: Boolean) {
        this.muted = muted
        if (muted) tts.stop()
    }

    override fun shutdown() {
        tts.stop()
        tts.shutdown()
    }

    private companion object {
        const val UTTERANCE_ID = "maplibre-navigation-compose"
    }
}
