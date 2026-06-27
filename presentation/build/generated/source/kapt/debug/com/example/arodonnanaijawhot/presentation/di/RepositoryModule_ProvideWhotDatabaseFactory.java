package com.example.arodonnanaijawhot.presentation.di;

import android.content.Context;
import com.example.arodonnanaijawhot.data.local.WhotDatabase;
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
public final class RepositoryModule_ProvideWhotDatabaseFactory implements Factory<WhotDatabase> {
  private final Provider<Context> contextProvider;

  public RepositoryModule_ProvideWhotDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public WhotDatabase get() {
    return provideWhotDatabase(contextProvider.get());
  }

  public static RepositoryModule_ProvideWhotDatabaseFactory create(
      Provider<Context> contextProvider) {
    return new RepositoryModule_ProvideWhotDatabaseFactory(contextProvider);
  }

  public static WhotDatabase provideWhotDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideWhotDatabase(context));
  }
}
