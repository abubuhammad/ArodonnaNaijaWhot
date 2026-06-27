package com.example.arodonnanaijawhot.presentation.di;

import android.content.Context;
import com.example.arodonnanaijawhot.presentation.service.AssetPreferences;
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
public final class AssetModule_ProvideAssetPreferencesFactory implements Factory<AssetPreferences> {
  private final Provider<Context> contextProvider;

  public AssetModule_ProvideAssetPreferencesFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public AssetPreferences get() {
    return provideAssetPreferences(contextProvider.get());
  }

  public static AssetModule_ProvideAssetPreferencesFactory create(
      Provider<Context> contextProvider) {
    return new AssetModule_ProvideAssetPreferencesFactory(contextProvider);
  }

  public static AssetPreferences provideAssetPreferences(Context context) {
    return Preconditions.checkNotNullFromProvides(AssetModule.INSTANCE.provideAssetPreferences(context));
  }
}
