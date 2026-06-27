package com.example.arodonnanaijawhot.presentation.service;

/**
 * Manages persistent storage of user preferences for audio and card skins
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/service/AssetPreferences;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getCardSkin", "Lcom/example/arodonnanaijawhot/presentation/model/CardSkin;", "getMusicVolume", "", "getSoundEffectsVolume", "getVoicePack", "Lcom/example/arodonnanaijawhot/presentation/model/VoicePack;", "isAudioEnabled", "", "isMusicEnabled", "isVoiceAnnouncementsEnabled", "resetToDefaults", "", "setAudioEnabled", "enabled", "setCardSkin", "cardSkin", "setMusicEnabled", "setMusicVolume", "volume", "setSoundEffectsVolume", "setVoiceAnnouncementsEnabled", "setVoicePack", "voicePack", "Companion", "presentation_debug"})
public final class AssetPreferences {
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "whot_asset_preferences";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_VOICE_PACK = "voice_pack";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_CARD_SKIN = "card_skin";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_AUDIO_ENABLED = "audio_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_VOICE_ANNOUNCEMENTS = "voice_announcements";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_MUSIC_ENABLED = "music_enabled";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_SOUND_EFFECTS_VOLUME = "sound_effects_volume";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_MUSIC_VOLUME = "music_volume";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.arodonnanaijawhot.presentation.service.AssetPreferences.Companion Companion = null;
    
    public AssetPreferences(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * Save selected voice pack
     */
    public final void setVoicePack(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.VoicePack voicePack) {
    }
    
    /**
     * Get saved voice pack (defaults to VOICE_1)
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.presentation.model.VoicePack getVoicePack() {
        return null;
    }
    
    /**
     * Save selected card skin
     */
    public final void setCardSkin(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.CardSkin cardSkin) {
    }
    
    /**
     * Get saved card skin (defaults to DEFAULT)
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.presentation.model.CardSkin getCardSkin() {
        return null;
    }
    
    /**
     * Save audio enabled state
     */
    public final void setAudioEnabled(boolean enabled) {
    }
    
    /**
     * Get audio enabled state (defaults to true)
     */
    public final boolean isAudioEnabled() {
        return false;
    }
    
    /**
     * Save voice announcements enabled state
     */
    public final void setVoiceAnnouncementsEnabled(boolean enabled) {
    }
    
    /**
     * Get voice announcements enabled state (defaults to true)
     */
    public final boolean isVoiceAnnouncementsEnabled() {
        return false;
    }
    
    /**
     * Save music/background sound enabled state
     */
    public final void setMusicEnabled(boolean enabled) {
    }
    
    /**
     * Get music enabled state (defaults to true)
     */
    public final boolean isMusicEnabled() {
        return false;
    }
    
    /**
     * Save sound effects volume (0-100)
     */
    public final void setSoundEffectsVolume(int volume) {
    }
    
    /**
     * Get sound effects volume (0-100, defaults to 100)
     */
    public final int getSoundEffectsVolume() {
        return 0;
    }
    
    /**
     * Save music volume (0-100)
     */
    public final void setMusicVolume(int volume) {
    }
    
    /**
     * Get music volume (0-100, defaults to 70)
     */
    public final int getMusicVolume() {
        return 0;
    }
    
    /**
     * Reset all preferences to defaults
     */
    public final void resetToDefaults() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/service/AssetPreferences$Companion;", "", "()V", "KEY_AUDIO_ENABLED", "", "KEY_CARD_SKIN", "KEY_MUSIC_ENABLED", "KEY_MUSIC_VOLUME", "KEY_SOUND_EFFECTS_VOLUME", "KEY_VOICE_ANNOUNCEMENTS", "KEY_VOICE_PACK", "PREFS_NAME", "presentation_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}