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
public final class CreateGameUseCase_Factory implements Factory<CreateGameUseCase> {
  @Override
  public CreateGameUseCase get() {
    return newInstance();
  }

  public static CreateGameUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CreateGameUseCase newInstance() {
    return new CreateGameUseCase();
  }

  private static final class InstanceHolder {
    static final CreateGameUseCase_Factory INSTANCE = new CreateGameUseCase_Factory();
  }
}
