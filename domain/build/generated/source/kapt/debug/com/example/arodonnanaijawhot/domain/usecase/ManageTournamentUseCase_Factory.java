package com.example.arodonnanaijawhot.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ManageTournamentUseCase_Factory implements Factory<ManageTournamentUseCase> {
  @Override
  public ManageTournamentUseCase get() {
    return newInstance();
  }

  public static ManageTournamentUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ManageTournamentUseCase newInstance() {
    return new ManageTournamentUseCase();
  }

  private static final class InstanceHolder {
    static final ManageTournamentUseCase_Factory INSTANCE = new ManageTournamentUseCase_Factory();
  }
}
