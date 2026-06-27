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
public final class ManageStakingUseCase_Factory implements Factory<ManageStakingUseCase> {
  @Override
  public ManageStakingUseCase get() {
    return newInstance();
  }

  public static ManageStakingUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ManageStakingUseCase newInstance() {
    return new ManageStakingUseCase();
  }

  private static final class InstanceHolder {
    static final ManageStakingUseCase_Factory INSTANCE = new ManageStakingUseCase_Factory();
  }
}
