package org.maplibre.navigation.ui.compose.voice

import platform.AVFAudio.AVSpeechBoundary
import platform.AVFAudio.AVSpeechSynthesisVoice
import platform.AVFAudio.AVSpeechSynthesizer
import platform.AVFAudio.AVSpeechUtterance

/**
 * Реализация [SpeechPlayer] на iOS через [AVSpeechSynthesizer].
 */
class IosSpeechPlayer(
    private val language: String = "en-US",
) : SpeechPlayer {

    private val synthesizer = AVSpeechSynthesizer()
    private var muted = false

    override fun play(announcement: String) {
        if (muted) return
        val utterance = AVSpeechUtterance(string = announcement)
        AVSpeechSynthesisVoice.voiceWithLanguage(language)?.let { utterance.voice = it }
        synthesizer.speakUtterance(utterance)
    }

    override fun setMuted(muted: Boolean) {
        this.muted = muted
        if (muted) {
            synthesizer.stopSpeakingAtBoundary(AVSpeechBoundary.AVSpeechBoundaryImmediate)
        }
    }

    override fun shutdown() {
        synthesizer.stopSpeakingAtBoundary(AVSpeechBoundary.AVSpeechBoundaryImmediate)
    }
}
