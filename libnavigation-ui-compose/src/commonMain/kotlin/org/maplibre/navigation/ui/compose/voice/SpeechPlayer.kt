package org.maplibre.navigation.ui.compose.voice

/**
 * Проигрыватель голосовых инструкций — кроссплатформенная абстракция.
 *
 * Реализации: Android — `AndroidSpeechPlayer` (TextToSpeech), iOS —
 * `IosSpeechPlayer` (AVSpeechSynthesizer). По умолчанию [NoOpSpeechPlayer].
 * Источник озвучиваемого текста — `VoiceInstructions.announcement` из ядра.
 */
interface SpeechPlayer {
    /** Проговорить объявление (игнорируется в состоянии mute). */
    fun play(announcement: String)

    /** Включить/выключить звук; в mute текущее воспроизведение останавливается. */
    fun setMuted(muted: Boolean)

    /** Освободить ресурсы (вызывать при завершении навигации). */
    fun shutdown()
}

/** Реализация-заглушка: ничего не озвучивает. Значение по умолчанию для [SpeechPlayer]. */
class NoOpSpeechPlayer : SpeechPlayer {
    override fun play(announcement: String) = Unit
    override fun setMuted(muted: Boolean) = Unit
    override fun shutdown() = Unit
}
