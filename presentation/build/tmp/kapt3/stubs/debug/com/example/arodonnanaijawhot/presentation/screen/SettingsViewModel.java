package com.example.arodonnanaijawhot.presentation.screen;

/**
 * ViewModel for managing settings including audio and card skin preferences
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020\u000eJ\u000e\u0010)\u001a\u00020\'2\u0006\u0010*\u001a\u00020\u0010J\u000e\u0010+\u001a\u00020\'2\u0006\u0010,\u001a\u00020\u000bJ\u000e\u0010-\u001a\u00020\'2\u0006\u0010.\u001a\u00020\u0014J\u000e\u0010/\u001a\u00020\'2\u0006\u0010,\u001a\u00020\u000bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019\u00a8\u00060"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/screen/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "assetPreferences", "Lcom/example/arodonnanaijawhot/presentation/service/AssetPreferences;", "audioManager", "Lcom/example/arodonnanaijawhot/presentation/service/AudioManager;", "cardSkinManager", "Lcom/example/arodonnanaijawhot/presentation/service/CardSkinManager;", "(Lcom/example/arodonnanaijawhot/presentation/service/AssetPreferences;Lcom/example/arodonnanaijawhot/presentation/service/AudioManager;Lcom/example/arodonnanaijawhot/presentation/service/CardSkinManager;)V", "_audioEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_availableCardSkins", "", "Lcom/example/arodonnanaijawhot/presentation/model/CardSkin;", "_availableVoicePacks", "Lcom/example/arodonnanaijawhot/presentation/model/VoicePack;", "_selectedCardSkin", "_selectedVoicePack", "_soundEffectsVolume", "", "_voiceAnnouncementsEnabled", "audioEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "getAudioEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "availableCardSkins", "getAvailableCardSkins", "availableVoicePacks", "getAvailableVoicePacks", "selectedCardSkin", "getSelectedCardSkin", "selectedVoicePack", "getSelectedVoicePack", "soundEffectsVolume", "getSoundEffectsVolume", "voiceAnnouncementsEnabled", "getVoiceAnnouncementsEnabled", "selectCardSkin", "", "cardSkin", "selectVoicePack", "voicePack", "setAudioEnabled", "enabled", "setSoundEffectsVolume", "volume", "setVoiceAnnouncementsEnabled", "presentation_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.AssetPreferences assetPreferences = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.AudioManager audioManager = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.presentation.service.CardSkinManager cardSkinManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.presentation.model.VoicePack> _selectedVoicePack = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.model.VoicePack> selectedVoicePack = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.arodonnanaijawhot.presentation.model.CardSkin> _selectedCardSkin = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.model.CardSkin> selectedCardSkin = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _audioEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> audioEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _voiceAnnouncementsEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> voiceAnnouncementsEnabled = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Float> _soundEffectsVolume = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Float> soundEffectsVolume = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.VoicePack>> _availableVoicePacks = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.VoicePack>> availableVoicePacks = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.CardSkin>> _availableCardSkins = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.CardSkin>> availableCardSkins = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.AssetPreferences assetPreferences, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.AudioManager audioManager, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.service.CardSkinManager cardSkinManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.model.VoicePack> getSelectedVoicePack() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.arodonnanaijawhot.presentation.model.CardSkin> getSelectedCardSkin() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getAudioEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getVoiceAnnouncementsEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Float> getSoundEffectsVolume() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.VoicePack>> getAvailableVoicePacks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.model.CardSkin>> getAvailableCardSkins() {
        return null;
    }
    
    public final void selectVoicePack(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.VoicePack voicePack) {
    }
    
    public final void selectCardSkin(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.model.CardSkin cardSkin) {
    }
    
    public final void setAudioEnabled(boolean enabled) {
    }
    
    public final void setVoiceAnnouncementsEnabled(boolean enabled) {
    }
    
    public final void setSoundEffectsVolume(float volume) {
    }
}