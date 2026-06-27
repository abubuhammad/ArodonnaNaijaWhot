package com.example.arodonnanaijawhot.presentation.viewmodel;

/**
 * ViewModel for wallet operations and balance management.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tJ\b\u0010%\u001a\u00020!H\u0002J\"\u0010&\u001a\u00020!2\u0006\u0010\'\u001a\u00020\t2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020!0)J\u0016\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tJ\u001e\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\tJ\u0006\u0010/\u001a\u00020!J@\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u00104\u001a\u00020\t2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020!0)J\u001e\u00106\u001a\u00020!2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\t2\u0006\u00107\u001a\u00020\tR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/WalletViewModel;", "Landroidx/lifecycle/ViewModel;", "walletRepository", "Lcom/example/arodonnanaijawhot/data/repository/WalletRepository;", "stakingRepository", "Lcom/example/arodonnanaijawhot/data/repository/StakingRepository;", "(Lcom/example/arodonnanaijawhot/data/repository/WalletRepository;Lcom/example/arodonnanaijawhot/data/repository/StakingRepository;)V", "_errorMessageFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_loadingFlow", "", "_ngnBalanceFlow", "", "_transactionHistoryFlow", "", "Lcom/example/arodonnanaijawhot/presentation/screen/wallet/TransactionItemUI;", "_usdtBalanceFlow", "currentToken", "currentUserId", "errorMessageFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getErrorMessageFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "loadingFlow", "getLoadingFlow", "ngnBalanceFlow", "getNgnBalanceFlow", "transactionHistoryFlow", "getTransactionHistoryFlow", "usdtBalanceFlow", "getUsdtBalanceFlow", "depositFiat", "", "amount", "currency", "paymentMethod", "fetchTransactionHistory", "getCryptoDepositAddress", "cryptocurrency", "onAddressGenerated", "Lkotlin/Function1;", "initialize", "userId", "token", "lockStake", "gameSessionId", "refreshWallet", "settleStake", "escrowId", "winnerId", "loserIds", "proof", "onSettlementComplete", "withdraw", "destinationAddress", "presentation_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WalletViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.repository.WalletRepository walletRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.repository.StakingRepository stakingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentUserId = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String currentToken = "";
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _ngnBalanceFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> ngnBalanceFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Double> _usdtBalanceFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> usdtBalanceFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.screen.wallet.TransactionItemUI>> _transactionHistoryFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.screen.wallet.TransactionItemUI>> transactionHistoryFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _loadingFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> loadingFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _errorMessageFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> errorMessageFlow = null;
    
    @javax.inject.Inject()
    public WalletViewModel(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.repository.WalletRepository walletRepository, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.repository.StakingRepository stakingRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getNgnBalanceFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getUsdtBalanceFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.arodonnanaijawhot.presentation.screen.wallet.TransactionItemUI>> getTransactionHistoryFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getLoadingFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getErrorMessageFlow() {
        return null;
    }
    
    /**
     * Initializes the wallet ViewModel with user ID and token.
     */
    public final void initialize(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String token) {
    }
    
    /**
     * Refreshes wallet balance from the server.
     */
    public final void refreshWallet() {
    }
    
    /**
     * Fetches transaction history.
     */
    private final void fetchTransactionHistory() {
    }
    
    /**
     * Initiates a fiat deposit.
     */
    public final void depositFiat(double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentMethod) {
    }
    
    /**
     * Gets crypto deposit address.
     */
    public final void getCryptoDepositAddress(@org.jetbrains.annotations.NotNull()
    java.lang.String cryptocurrency, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onAddressGenerated) {
    }
    
    /**
     * Initiates a withdrawal.
     */
    public final void withdraw(double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String destinationAddress) {
    }
    
    /**
     * Locks stake amount in escrow for a game.
     */
    public final void lockStake(@org.jetbrains.annotations.NotNull()
    java.lang.String gameSessionId, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency) {
    }
    
    /**
     * Settles stake after game completion.
     */
    public final void settleStake(@org.jetbrains.annotations.NotNull()
    java.lang.String escrowId, @org.jetbrains.annotations.NotNull()
    java.lang.String winnerId, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> loserIds, @org.jetbrains.annotations.NotNull()
    java.lang.String proof, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Double, kotlin.Unit> onSettlementComplete) {
    }
}