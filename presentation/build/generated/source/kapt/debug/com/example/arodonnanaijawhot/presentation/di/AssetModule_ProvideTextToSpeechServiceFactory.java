package com.example.arodonnanaijawhot.presentation.di;

import android.content.Context;
import com.example.arodonnanaijawhot.presentation.service.TextToSpeechService;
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
public final class AssetModule_ProvideTextToSpeechServiceFactory implements Factory<TextToSpeechService> {
  private final Provider<Context> contextProvider;

  public AssetModule_ProvideTextToSpeechServiceFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public TextToSpeechService get() {
    return provideTextToSpeechService(contextProvider.get());
  }

  public static AssetModule_ProvideTextToSpeechServiceFactory create(
      Provider<Context> contextProvider) {
    return new AssetModule_ProvideTextToSpeechServiceFactory(contextProvider);
  }

  public static TextToSpeechService provideTextToSpeechService(Context context) {
    return Preconditions.checkNotNullFromProvides(AssetModule.INSTANCE.provideTextToSpeechService(context));
  }
}
