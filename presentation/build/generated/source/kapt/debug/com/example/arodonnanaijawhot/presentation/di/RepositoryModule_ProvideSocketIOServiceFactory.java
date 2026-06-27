package com.example.arodonnanaijawhot.presentation.di;

import com.example.arodonnanaijawhot.data.remote.SocketIOService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class RepositoryModule_ProvideSocketIOServiceFactory implements Factory<SocketIOService> {
  @Override
  public SocketIOService get() {
    return provideSocketIOService();
  }

  public static RepositoryModule_ProvideSocketIOServiceFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SocketIOService provideSocketIOService() {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideSocketIOService());
  }

  private static final class InstanceHolder {
    static final RepositoryModule_ProvideSocketIOServiceFactory INSTANCE = new RepositoryModule_ProvideSocketIOServiceFactory();
  }
}
