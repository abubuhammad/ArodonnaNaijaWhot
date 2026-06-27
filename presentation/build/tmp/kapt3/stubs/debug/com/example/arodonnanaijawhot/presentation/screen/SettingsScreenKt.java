package com.example.arodonnanaijawhot.presentation.screen;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\\\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\bH\u0003\u001a&\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003\u001a2\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\bH\u0003\u001a \u0010\u0016\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007\u001a&\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003\u001a2\u0010\u001d\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u001f\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\bH\u0003\u00a8\u0006!"}, d2 = {"AudioSettingsSection", "", "audioEnabled", "", "voiceAnnouncementsEnabled", "soundEffectsVolume", "", "onAudioEnabledChange", "Lkotlin/Function1;", "onVoiceAnnouncementsChange", "onVolumeChange", "CardSkinOptionCard", "cardSkin", "Lcom/example/arodonnanaijawhot/presentation/model/CardSkin;", "isSelected", "onSelect", "Lkotlin/Function0;", "CardSkinSelectionSection", "availableCardSkins", "", "selectedCardSkin", "onCardSkinSelected", "SettingsScreen", "onBackClick", "viewModel", "Lcom/example/arodonnanaijawhot/presentation/screen/SettingsViewModel;", "VoicePackCard", "voicePack", "Lcom/example/arodonnanaijawhot/presentation/model/VoicePack;", "VoicePackSelectionSection", "availableVoicePacks", "selectedVoicePack", "onVoicePackSelected", "presentation_debug"})
public final class SettingsScreenKt {
    
    /**
     * Settings screen with audio and card skin configuration
     */
    @androidx.compose.runtime.Composable()
    public static final void SettingsScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBackClick, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.presentation.screen.SettingsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AudioSettingsSection(boolean audioEnabled, boolean voiceAnnouncementsEnabled, float soundEffectsVolume, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onAudioEnabledChange, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onVoiceAnnouncementsChange, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onVolumeChange) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void VoicePackSelectionSection(java.util.List<? extends com.example.arodonnanaijawhot.presentation.model.VoicePack> availableVoicePacks, com.example.arodonnanaijawhot.presentation.model.VoicePack selectedVoicePack, kotlin.jvm.functions.Function1<? super com.example.arodonnanaijawhot.presentation.model.VoicePack, kotlin.Unit> onVoicePackSelected) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void VoicePackCard(com.example.arodonnanaijawhot.presentation.model.VoicePack voicePack, boolean isSelected, kotlin.jvm.functions.Function0<kotlin.Unit> onSelect) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CardSkinSelectionSection(java.util.List<? extends com.example.arodonnanaijawhot.presentation.model.CardSkin> availableCardSkins, com.example.arodonnanaijawhot.presentation.model.CardSkin selectedCardSkin, kotlin.jvm.functions.Function1<? super com.example.arodonnanaijawhot.presentation.model.CardSkin, kotlin.Unit> onCardSkinSelected) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CardSkinOptionCard(com.example.arodonnanaijawhot.presentation.model.CardSkin cardSkin, boolean isSelected, kotlin.jvm.functions.Function0<kotlin.Unit> onSelect) {
    }
}