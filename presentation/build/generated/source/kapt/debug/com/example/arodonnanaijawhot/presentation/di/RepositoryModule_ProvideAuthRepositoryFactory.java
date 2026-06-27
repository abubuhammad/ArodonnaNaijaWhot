package com.example.arodonnanaijawhot.presentation.di;

import com.example.arodonnanaijawhot.data.local.WhotDatabase;
import com.example.arodonnanaijawhot.data.remote.WhotApiService;
import com.example.arodonnanaijawhot.data.repository.AuthRepository;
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
public final class RepositoryModule_ProvideAuthRepositoryFactory implements Factory<AuthRepository> {
  private final Provider<WhotApiService> apiServiceProvider;

  private final Provider<WhotDatabase> databaseProvider;

  public RepositoryModule_ProvideAuthRepositoryFactory(Provider<WhotApiService> apiServiceProvider,
      Provider<WhotDatabase> databaseProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.databaseProvider = databaseProvider;
  }

  @Override
  public AuthRepository get() {
    return provideAuthRepository(apiServiceProvider.get(), databaseProvider.get());
  }

  public static RepositoryModule_ProvideAuthRepositoryFactory create(
      Provider<WhotApiService> apiServiceProvider, Provider<WhotDatabase> databaseProvider) {
    return new RepositoryModule_ProvideAuthRepositoryFactory(apiServiceProvider, databaseProvider);
  }

  public static AuthRepository provideAuthRepository(WhotApiService apiService,
      WhotDatabase database) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideAuthRepository(apiService, database));
  }
}
