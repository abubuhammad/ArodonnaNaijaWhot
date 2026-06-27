package com.example.arodonnanaijawhot.presentation.service;

/**
 * Service for voice announcements in the game.
 * Uses Android's TextToSpeech engine.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u000bJ\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/service/TextToSpeechService;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isMuted", "", "isReady", "tts", "Landroid/speech/tts/TextToSpeech;", "announceCardPlay", "", "cardName", "", "announceDraw", "announceEvent", "event", "announceWinner", "playerName", "onInit", "status", "", "setMuted", "muted", "shutdown", "speak", "text", "priority", "stop", "toggleMute", "presentation_debug"})
public final class TextToSpeechService implements android.speech.tts.TextToSpeech.OnInitListener {
    @org.jetbrains.annotations.Nullable()
    private android.speech.tts.TextToSpeech tts;
    private boolean isReady = false;
    private boolean isMuted = false;
    
    public TextToSpeechService(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @java.lang.Override()
    public void onInit(int status) {
    }
    
    /**
     * Speaks the given text.
     * @param text The text to speak.
     * @param priority If true, interrupts current speech; if false, queues the text.
     */
    public final void speak(@org.jetbrains.annotations.NotNull()
    java.lang.String text, boolean priority) {
    }
    
    /**
     * Announces a card play.
     */
    public final void announceCardPlay(@org.jetbrains.annotations.NotNull()
    java.lang.String cardName) {
    }
    
    /**
     * Announces a drawing action.
     */
    public final void announceDraw() {
    }
    
    /**
     * Announces a game event.
     */
    public final void announceEvent(@org.jetbrains.annotations.NotNull()
    java.lang.String event) {
    }
    
    /**
     * Announces the game winner.
     */
    public final void announceWinner(@org.jetbrains.annotations.NotNull()
    java.lang.String playerName) {
    }
    
    /**
     * Toggles mute state.
     */
    public final void toggleMute() {
    }
    
    /**
     * Sets the mute state.
     */
    public final void setMuted(boolean muted) {
    }
    
    /**
     * Stops all speech.
     */
    public final void stop() {
    }
    
    /**
     * Releases all TTS resources.
     */
    public final void shutdown() {
    }
}