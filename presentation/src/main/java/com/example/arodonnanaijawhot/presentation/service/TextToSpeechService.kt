package com.example.arodonnanaijawhot.presentation.service

import android.content.Context
import android.speech.tts.TextToSpeech
import timber.log.Timber
import java.util.Locale

/**
 * Service for voice announcements in the game.
 * Uses Android's TextToSpeech engine.
 */
class TextToSpeechService(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var isMuted = false

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Timber.e("Language not supported by TTS")
                isReady = false
            } else {
                isReady = true
                Timber.d("TextToSpeech initialized successfully")
            }
        } else {
            Timber.e("TextToSpeech initialization failed with status: $status")
            isReady = false
        }
    }

    /**
     * Speaks the given text.
     * @param text The text to speak.
     * @param priority If true, interrupts current speech; if false, queues the text.
     */
    fun speak(text: String, priority: Boolean = false) {
        if (!isReady || isMuted || text.isEmpty()) return

        val queueMode = if (priority) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD

        tts?.speak(text, queueMode, null)
        Timber.d("Speaking: $text")
    }

    /**
     * Announces a card play.
     */
    fun announceCardPlay(cardName: String) {
        speak("$cardName", priority = true)
    }

    /**
     * Announces a drawing action.
     */
    fun announceDraw() {
        speak("Draw card", priority = true)
    }

    /**
     * Announces a game event.
     */
    fun announceEvent(event: String) {
        speak(event, priority = true)
    }

    /**
     * Announces the game winner.
     */
    fun announceWinner(playerName: String) {
        speak("$playerName wins!", priority = true)
    }

    /**
     * Toggles mute state.
     */
    fun toggleMute() {
        isMuted = !isMuted
        Timber.d("TTS muted: $isMuted")
    }

    /**
     * Sets the mute state.
     */
    fun setMuted(muted: Boolean) {
        isMuted = muted
    }

    /**
     * Stops all speech.
     */
    fun stop() {
        tts?.stop()
    }

    /**
     * Releases all TTS resources.
     */
    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        Timber.d("TextToSpeech shut down")
    }
}
