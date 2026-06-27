package com.example.arodonnanaijawhot.presentation.screen;

import com.example.arodonnanaijawhot.presentation.service.AssetPreferences;
import com.example.arodonnanaijawhot.presentation.service.AudioManager;
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<AssetPreferences> assetPreferencesProvider;

  private final Provider<AudioManager> audioManagerProvider;

  private final Provider<CardSkinManager> cardSkinManagerProvider;

  public SettingsViewModel_Factory(Provider<AssetPreferences> assetPreferencesProvider,
      Provider<AudioManager> audioManagerProvider,
      Provider<CardSkinManager> cardSkinManagerProvider) {
    this.assetPreferencesProvider = assetPreferencesProvider;
    this.audioManagerProvider = audioManagerProvider;
    this.cardSkinManagerProvider = cardSkinManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(assetPreferencesProvider.get(), audioManagerProvider.get(), cardSkinManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<AssetPreferences> assetPreferencesProvider,
      Provider<AudioManager> audioManagerProvider,
      Provider<CardSkinManager> cardSkinManagerProvider) {
    return new SettingsViewModel_Factory(assetPreferencesProvider, audioManagerProvider, cardSkinManagerProvider);
  }

  public static SettingsViewModel newInstance(AssetPreferences assetPreferences,
      AudioManager audioManager, CardSkinManager cardSkinManager) {
    return new SettingsViewModel(assetPreferences, audioManager, cardSkinManager);
  }
}
