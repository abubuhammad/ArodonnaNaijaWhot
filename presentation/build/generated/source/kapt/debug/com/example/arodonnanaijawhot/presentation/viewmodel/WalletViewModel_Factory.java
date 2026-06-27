package com.example.arodonnanaijawhot.presentation.viewmodel;

import com.example.arodonnanaijawhot.data.repository.StakingRepository;
import com.example.arodonnanaijawhot.data.repository.WalletRepository;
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
public final class WalletViewModel_Factory implements Factory<WalletViewModel> {
  private final Provider<WalletRepository> walletRepositoryProvider;

  private final Provider<StakingRepository> stakingRepositoryProvider;

  public WalletViewModel_Factory(Provider<WalletRepository> walletRepositoryProvider,
      Provider<StakingRepository> stakingRepositoryProvider) {
    this.walletRepositoryProvider = walletRepositoryProvider;
    this.stakingRepositoryProvider = stakingRepositoryProvider;
  }

  @Override
  public WalletViewModel get() {
    return newInstance(walletRepositoryProvider.get(), stakingRepositoryProvider.get());
  }

  public static WalletViewModel_Factory create(Provider<WalletRepository> walletRepositoryProvider,
      Provider<StakingRepository> stakingRepositoryProvider) {
    return new WalletViewModel_Factory(walletRepositoryProvider, stakingRepositoryProvider);
  }

  public static WalletViewModel newInstance(WalletRepository walletRepository,
      StakingRepository stakingRepository) {
    return new WalletViewModel(walletRepository, stakingRepository);
  }
}
