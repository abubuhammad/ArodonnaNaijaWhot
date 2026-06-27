package com.example.arodonnanaijawhot.presentation.service

import android.content.Context
import android.content.SharedPreferences
import com.example.arodonnanaijawhot.presentation.model.CardSkin
import com.example.arodonnanaijawhot.presentation.model.VoicePack
import timber.log.Timber

/**
 * Manages persistent storage of user preferences for audio and card skins
 */
class AssetPreferences(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )
    
    /**
     * Save selected voice pack
     */
    fun setVoicePack(voicePack: VoicePack) {
        prefs.edit().putString(KEY_VOICE_PACK, voicePack.resourceName).apply()
        Timber.d("Saved voice pack: ${voicePack.resourceName}")
    }
    
    /**
     * Get saved voice pack (defaults to VOICE_1)
     */
    fun getVoicePack(): VoicePack {
        val resourceName = prefs.getString(KEY_VOICE_PACK, VoicePack.VOICE_1.resourceName) ?: VoicePack.VOICE_1.resourceName
        return VoicePack.fromResourceName(resourceName) ?: VoicePack.VOICE_1
    }
    
    /**
     * Save selected card skin
     */
    fun setCardSkin(cardSkin: CardSkin) {
        prefs.edit().putString(KEY_CARD_SKIN, cardSkin.resourceFolder).apply()
        Timber.d("Saved card skin: ${cardSkin.resourceFolder}")
    }
    
    /**
     * Get saved card skin (defaults to DEFAULT)
     */
    fun getCardSkin(): CardSkin {
        val resourceFolder = prefs.getString(KEY_CARD_SKIN, CardSkin.DEFAULT.resourceFolder) ?: CardSkin.DEFAULT.resourceFolder
        return CardSkin.fromResourceFolder(resourceFolder) ?: CardSkin.DEFAULT
    }
    
    /**
     * Save audio enabled state
     */
    fun setAudioEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUDIO_ENABLED, enabled).apply()
    }
    
    /**
     * Get audio enabled state (defaults to true)
     */
    fun isAudioEnabled(): Boolean {
        return prefs.getBoolean(KEY_AUDIO_ENABLED, true)
    }
    
    /**
     * Save voice announcements enabled state
     */
    fun setVoiceAnnouncementsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_VOICE_ANNOUNCEMENTS, enabled).apply()
    }
    
    /**
     * Get voice announcements enabled state (defaults to true)
     */
    fun isVoiceAnnouncementsEnabled(): Boolean {
        return prefs.getBoolean(KEY_VOICE_ANNOUNCEMENTS, true)
    }
    
    /**
     * Save music/background sound enabled state
     */
    fun setMusicEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_MUSIC_ENABLED, enabled).apply()
    }
    
    /**
     * Get music enabled state (defaults to true)
     */
    fun isMusicEnabled(): Boolean {
        return prefs.getBoolean(KEY_MUSIC_ENABLED, true)
    }
    
    /**
     * Save sound effects volume (0-100)
     */
    fun setSoundEffectsVolume(volume: Int) {
        val clampedVolume = volume.coerceIn(0, 100)
        prefs.edit().putInt(KEY_SOUND_EFFECTS_VOLUME, clampedVolume).apply()
    }
    
    /**
     * Get sound effects volume (0-100, defaults to 100)
     */
    fun getSoundEffectsVolume(): Int {
        return prefs.getInt(KEY_SOUND_EFFECTS_VOLUME, 100)
    }
    
    /**
     * Save music volume (0-100)
     */
    fun setMusicVolume(volume: Int) {
        val clampedVolume = volume.coerceIn(0, 100)
        prefs.edit().putInt(KEY_MUSIC_VOLUME, clampedVolume).apply()
    }
    
    /**
     * Get music volume (0-100, defaults to 70)
     */
    fun getMusicVolume(): Int {
        return prefs.getInt(KEY_MUSIC_VOLUME, 70)
    }
    
    /**
     * Reset all preferences to defaults
     */
    fun resetToDefaults() {
        prefs.edit().clear().apply()
        Timber.d("All preferences reset to defaults")
    }
    
    companion object {
        private const val PREFS_NAME = "whot_asset_preferences"
        private const val KEY_VOICE_PACK = "voice_pack"
        private const val KEY_CARD_SKIN = "card_skin"
        private const val KEY_AUDIO_ENABLED = "audio_enabled"
        private const val KEY_VOICE_ANNOUNCEMENTS = "voice_announcements"
        private const val KEY_MUSIC_ENABLED = "music_enabled"
        private const val KEY_SOUND_EFFECTS_VOLUME = "sound_effects_volume"
        private const val KEY_MUSIC_VOLUME = "music_volume"
    }
}
