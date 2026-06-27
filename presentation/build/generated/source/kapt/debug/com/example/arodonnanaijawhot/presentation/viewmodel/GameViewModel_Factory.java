package com.example.arodonnanaijawhot.presentation.viewmodel;

import com.example.arodonnanaijawhot.data.remote.SocketIOService;
import com.example.arodonnanaijawhot.domain.usecase.CreateGameUseCase;
import com.example.arodonnanaijawhot.presentation.service.AudioManager;
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager;
import com.example.arodonnanaijawhot.presentation.service.TextToSpeechService;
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
public final class GameViewModel_Factory implements Factory<GameViewModel> {
  private final Provider<AudioManager> audioManagerProvider;

  private final Provider<CardSkinManager> cardSkinManagerProvider;

  private final Provider<CreateGameUseCase> createGameUseCaseProvider;

  private final Provider<SocketIOService> socketServiceProvider;

  private final Provider<TextToSpeechService> ttsServiceProvider;

  public GameViewModel_Factory(Provider<AudioManager> audioManagerProvider,
      Provider<CardSkinManager> cardSkinManagerProvider,
      Provider<CreateGameUseCase> createGameUseCaseProvider,
      Provider<SocketIOService> socketServiceProvider,
      Provider<TextToSpeechService> ttsServiceProvider) {
    this.audioManagerProvider = audioManagerProvider;
    this.cardSkinManagerProvider = cardSkinManagerProvider;
    this.createGameUseCaseProvider = createGameUseCaseProvider;
    this.socketServiceProvider = socketServiceProvider;
    this.ttsServiceProvider = ttsServiceProvider;
  }

  @Override
  public GameViewModel get() {
    return newInstance(audioManagerProvider.get(), cardSkinManagerProvider.get(), createGameUseCaseProvider.get(), socketServiceProvider.get(), ttsServiceProvider.get());
  }

  public static GameViewModel_Factory create(Provider<AudioManager> audioManagerProvider,
      Provider<CardSkinManager> cardSkinManagerProvider,
      Provider<CreateGameUseCase> createGameUseCaseProvider,
      Provider<SocketIOService> socketServiceProvider,
      Provider<TextToSpeechService> ttsServiceProvider) {
    return new GameViewModel_Factory(audioManagerProvider, cardSkinManagerProvider, createGameUseCaseProvider, socketServiceProvider, ttsServiceProvider);
  }

  public static GameViewModel newInstance(AudioManager audioManager,
      CardSkinManager cardSkinManager, CreateGameUseCase createGameUseCase,
      SocketIOService socketService, TextToSpeechService ttsService) {
    return new GameViewModel(audioManager, cardSkinManager, createGameUseCase, socketService, ttsService);
  }
}
