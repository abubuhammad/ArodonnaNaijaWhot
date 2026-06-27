package com.example.arodonnanaijawhot.presentation.viewmodel;

import com.example.arodonnanaijawhot.domain.usecase.ManageTournamentUseCase;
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
public final class TournamentViewModel_Factory implements Factory<TournamentViewModel> {
  private final Provider<ManageTournamentUseCase> manageTournamentUseCaseProvider;

  public TournamentViewModel_Factory(
      Provider<ManageTournamentUseCase> manageTournamentUseCaseProvider) {
    this.manageTournamentUseCaseProvider = manageTournamentUseCaseProvider;
  }

  @Override
  public TournamentViewModel get() {
    return newInstance(manageTournamentUseCaseProvider.get());
  }

  public static TournamentViewModel_Factory create(
      Provider<ManageTournamentUseCase> manageTournamentUseCaseProvider) {
    return new TournamentViewModel_Factory(manageTournamentUseCaseProvider);
  }

  public static TournamentViewModel newInstance(ManageTournamentUseCase manageTournamentUseCase) {
    return new TournamentViewModel(manageTournamentUseCase);
  }
}
