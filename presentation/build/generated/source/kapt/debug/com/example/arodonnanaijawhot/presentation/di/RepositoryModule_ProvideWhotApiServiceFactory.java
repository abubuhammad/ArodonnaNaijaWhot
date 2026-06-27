package com.example.arodonnanaijawhot.presentation.di;

import com.example.arodonnanaijawhot.data.remote.WhotApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import retrofit2.Retrofit;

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
public final class RepositoryModule_ProvideWhotApiServiceFactory implements Factory<WhotApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public RepositoryModule_ProvideWhotApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public WhotApiService get() {
    return provideWhotApiService(retrofitProvider.get());
  }

  public static RepositoryModule_ProvideWhotApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new RepositoryModule_ProvideWhotApiServiceFactory(retrofitProvider);
  }

  public static WhotApiService provideWhotApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideWhotApiService(retrofit));
  }
}
