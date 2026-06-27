package com.example.arodonnanaijawhot.presentation.di;

import com.example.arodonnanaijawhot.data.remote.WhotApiService;
import com.example.arodonnanaijawhot.data.repository.StakingRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RepositoryModule_ProvideStakingRepositoryFactory implements Factory<StakingRepository> {
  private final Provider<WhotApiService> apiServiceProvider;

  public RepositoryModule_ProvideStakingRepositoryFactory(
      Provider<WhotApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public StakingRepository get() {
    return provideStakingRepository(apiServiceProvider.get());
  }

  public static RepositoryModule_ProvideStakingRepositoryFactory create(
      Provider<WhotApiService> apiServiceProvider) {
    return new RepositoryModule_ProvideStakingRepositoryFactory(apiServiceProvider);
  }

  public static StakingRepository provideStakingRepository(WhotApiService apiService) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideStakingRepository(apiService));
  }
}
