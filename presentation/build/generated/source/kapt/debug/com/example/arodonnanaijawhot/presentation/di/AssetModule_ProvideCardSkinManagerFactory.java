package com.example.arodonnanaijawhot.presentation.di;

import android.content.Context;
import com.example.arodonnanaijawhot.presentation.service.AssetPreferences;
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AssetModule_ProvideCardSkinManagerFactory implements Factory<CardSkinManager> {
  private final Provider<Context> contextProvider;

  private final Provider<AssetPreferences> assetPreferencesProvider;

  public AssetModule_ProvideCardSkinManagerFactory(Provider<Context> contextProvider,
      Provider<AssetPreferences> assetPreferencesProvider) {
    this.contextProvider = contextProvider;
    this.assetPreferencesProvider = assetPreferencesProvider;
  }

  @Override
  public CardSkinManager get() {
    return provideCardSkinManager(contextProvider.get(), assetPreferencesProvider.get());
  }

  public static AssetModule_ProvideCardSkinManagerFactory create(Provider<Context> contextProvider,
      Provider<AssetPreferences> assetPreferencesProvider) {
    return new AssetModule_ProvideCardSkinManagerFactory(contextProvider, assetPreferencesProvider);
  }

  public static CardSkinManager provideCardSkinManager(Context context,
      AssetPreferences assetPreferences) {
    return Preconditions.checkNotNullFromProvides(AssetModule.INSTANCE.provideCardSkinManager(context, assetPreferences));
  }
}
