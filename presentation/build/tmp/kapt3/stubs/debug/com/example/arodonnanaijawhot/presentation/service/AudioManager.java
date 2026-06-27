package com.example.arodonnanaijawhot.presentation.service;

/**
 * Manages audio playback for game events with support for multiple voice packs.
 * Handles sound effects and voice announcements for all game events.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u000f\u001a\u00020\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0006\u0010\u0013\u001a\u00020\nJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\nJ\u0016\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/service/AudioManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentMediaPlayer", "Landroid/media/MediaPlayer;", "currentVoicePack", "Lcom/example/arodonnanaijawhot/presentation/model/VoicePack;", "isEnabled", "", "soundMap", "", "Lcom/example/arodonnanaijawhot/presentation/model/SoundEvent;", "", "getCurrentVoicePack", "getSoundResourceId", "", "soundName", "isAudioEnabled", "playSound", "", "soundEvent", "useVoice", "(Lcom/example/arodonnanaijawhot/presentation/model/SoundEvent;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playSoundSequence", "soundEvents", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "setAudioEnabled", "enabled", "setVoicePack", "voicePack", "(Lcom/example/arodonnanaijawhot/presentation/model/VoicePack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopCurrentSound", "presentation_debug"})
public final class AudioManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private android.media.MediaPlayer currentMediaPlayer;
    private boolean isEnabled = true;
    @org.jetbrains.annotations.NotNull()
    private com.example.arodonnanaijawhot.presentation.model.VoicePack currentVoicePack = com.example.arodonnanaijawhot.presentation.model.VoicePack.VOICE_1;
    
    /**
     * Available sound effects for each game event
     */
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.example.arodonnanaijawhot.presentation.model.SoundEvent, java.lang.String> soundMap = null;
    
    public AudioManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * Play a sound effect with optional voice pack
     * @param soundEvent The game event sound to play
     * @param useVoice Whether to use voice pack (false = use default sound)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object playSound(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.SoundEvent soundEvent, boolean useVoice, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Play multiple sounds in sequence
     * @param soundEvents List of sounds to play
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object playSoundSequence(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.example.arodonnanaijawhot.presentation.model.SoundEvent> soundEvents, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Change the current voice pack
     * @param voicePack The voice pack to switch to
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setVoicePack(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.VoicePack voicePack, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Get current voice pack
     */
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.presentation.model.VoicePack getCurrentVoicePack() {
        return null;
    }
    
    /**
     * Toggle audio on/off
     */
    public final void setAudioEnabled(boolean enabled) {
    }
    
    /**
     * Check if audio is enabled
     */
    public final boolean isAudioEnabled() {
        return false;
    }
    
    /**
     * Stop currently playing sound
     */
    public final void stopCurrentSound() {
    }
    
    /**
     * Get sound resource ID by name
     * Constructs the raw resource ID from sound name and voice pack.
     * Tries voice-specific sound first, then falls back to common sound.
     */
    private final int getSoundResourceId(java.lang.String soundName) {
        return 0;
    }
    
    /**
     * Cleanup resources
     */
    public final void release() {
    }
}