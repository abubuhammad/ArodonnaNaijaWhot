package com.example.arodonnanaijawhot.presentation.service

import android.content.Context
import android.media.MediaPlayer
import com.example.arodonnanaijawhot.presentation.model.SoundEvent
import com.example.arodonnanaijawhot.presentation.model.VoicePack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber

/**
 * Manages audio playback for game events with support for multiple voice packs.
 * Handles sound effects and voice announcements for all game events.
 */
class AudioManager(private val context: Context) {
    
    private var currentMediaPlayer: MediaPlayer? = null
    private var isEnabled = true
    private var currentVoicePack = VoicePack.VOICE_1
    
    /**
     * Available sound effects for each game event
     */
    private val soundMap = mapOf(
        // Basic game sounds
        SoundEvent.GAME_START to "start",
        SoundEvent.DRAW_CARD to "drawcard",
        SoundEvent.CHANGE_CARD to "changecard",
        SoundEvent.PLAY_CARD to "play", // Will use voice-specific file
        
        // Demand sounds
        SoundEvent.DEMAND_CIRCLE to "givemecircle",
        SoundEvent.DEMAND_CROSS to "givemecross",
        SoundEvent.DEMAND_SQUARE to "givemesquare",
        SoundEvent.DEMAND_STAR to "givemestar",
        SoundEvent.DEMAND_TRIANGLE to "givemetryangle",
        
        // Special card sounds
        SoundEvent.CARD_PICK_TWO to "picktwo",
        SoundEvent.CARD_PICK_THREE to "pickthree",
        SoundEvent.CARD_SUSPEND to "suspension",
        SoundEvent.CARD_WHOT to "whot",
        SoundEvent.CARD_GENERAL_MARKET to "generalmarket",
        
        // Player action sounds
        SoundEvent.PLAYER_GIVE_ME_CIRCLE to "givemecircle",
        SoundEvent.PLAYER_HOLD_ON to "holdon",
        SoundEvent.PLAYER_CONTINUE to "continue",
        SoundEvent.PLAYER_CHECK_UP to "checkup",
        
        // Game state sounds
        SoundEvent.GAME_PAUSE to "pause",
        SoundEvent.GAME_RESUME to "resume",
        SoundEvent.VOICE_CHANGED to "voicechanged"
    )
    
    /**
     * Play a sound effect with optional voice pack
     * @param soundEvent The game event sound to play
     * @param useVoice Whether to use voice pack (false = use default sound)
     */
    suspend fun playSound(soundEvent: SoundEvent, useVoice: Boolean = false) {
        if (!isEnabled) return
        
        withContext(Dispatchers.Main) {
            try {
                val soundName = soundMap[soundEvent] ?: return@withContext
                val resourceId = getSoundResourceId(soundName)
                
                if (resourceId == 0) {
                    Timber.w("Sound resource not found for: $soundName")
                    return@withContext
                }
                
                // Release previous player
                currentMediaPlayer?.release()
                
                // Create and play new player
                currentMediaPlayer = MediaPlayer.create(context, resourceId).apply {
                    setOnCompletionListener {
                        release()
                        currentMediaPlayer = null
                    }
                    start()
                }
                
                Timber.d("Playing sound: $soundName")
            } catch (e: Exception) {
                Timber.e(e, "Error playing sound: ${soundEvent.name}")
            }
        }
    }
    
    /**
     * Play multiple sounds in sequence
     * @param soundEvents List of sounds to play
     */
    suspend fun playSoundSequence(soundEvents: List<SoundEvent>) {
        soundEvents.forEach { sound ->
            playSound(sound)
            withContext(Dispatchers.Main) {
                Thread.sleep(500) // Brief pause between sounds
            }
        }
    }
    
    /**
     * Change the current voice pack
     * @param voicePack The voice pack to switch to
     */
    suspend fun setVoicePack(voicePack: VoicePack) {
        currentVoicePack = voicePack
        Timber.d("Voice pack changed to: ${voicePack.displayName}")
        playSound(SoundEvent.VOICE_CHANGED)
    }
    
    /**
     * Get current voice pack
     */
    fun getCurrentVoicePack(): VoicePack = currentVoicePack
    
    /**
     * Toggle audio on/off
     */
    fun setAudioEnabled(enabled: Boolean) {
        isEnabled = enabled
        if (!enabled) {
            stopCurrentSound()
        }
    }
    
    /**
     * Check if audio is enabled
     */
    fun isAudioEnabled(): Boolean = isEnabled
    
    /**
     * Stop currently playing sound
     */
    fun stopCurrentSound() {
        try {
            currentMediaPlayer?.let {
                if (it.isPlaying) {
                    it.stop()
                }
                it.release()
                currentMediaPlayer = null
            }
        } catch (e: Exception) {
            Timber.e(e, "Error stopping sound")
        }
    }
    
    /**
     * Get sound resource ID by name
     * Constructs the raw resource ID from sound name and voice pack.
     * Tries voice-specific sound first, then falls back to common sound.
     */
    private fun getSoundResourceId(soundName: String): Int {
        // Try with voice pack suffix first (e.g., "picktwo_voice1")
        val voiceSpecificName = "${soundName}_${currentVoicePack.resourceName}"
        val voiceResId = context.resources.getIdentifier(
            voiceSpecificName,
            "raw",
            context.packageName
        )
        
        if (voiceResId != 0) return voiceResId
        
        // Fallback to common sound name (e.g., "picktwo")
        return context.resources.getIdentifier(
            soundName,
            "raw",
            context.packageName
        )
    }
    
    /**
     * Cleanup resources
     */
    fun release() {
        stopCurrentSound()
        currentMediaPlayer = null
    }
}
