package com.example.arodonnanaijawhot.data.repository;

/**
 * Repository for wallet operations.
 * Handles balance management, deposits, withdrawals, and transaction history.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u000fJ*\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00152\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00152\u0006\u0010\f\u001a\u00020\u000bJ<\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010!J<\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010!J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/example/arodonnanaijawhot/data/repository/WalletRepository;", "", "apiService", "Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "walletDao", "Lcom/example/arodonnanaijawhot/data/local/WalletDao;", "transactionDao", "Lcom/example/arodonnanaijawhot/data/local/TransactionDao;", "(Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;Lcom/example/arodonnanaijawhot/data/local/WalletDao;Lcom/example/arodonnanaijawhot/data/local/TransactionDao;)V", "getCryptoDepositAddress", "Lcom/example/arodonnanaijawhot/core/util/Result;", "", "userId", "cryptocurrency", "token", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "", "Lcom/example/arodonnanaijawhot/data/model/TransactionEntity;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistoryFlow", "Lkotlinx/coroutines/flow/Flow;", "limit", "", "getWallet", "Lcom/example/arodonnanaijawhot/data/model/WalletEntity;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWalletFlow", "initiateFiatDeposit", "amount", "", "currency", "paymentMethod", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiateWithdrawal", "destinationAddress", "refreshWallet", "data_debug"})
public final class WalletRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.remote.WhotApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.local.WalletDao walletDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.local.TransactionDao transactionDao = null;
    
    public WalletRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.local.WalletDao walletDao, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.local.TransactionDao transactionDao) {
        super();
    }
    
    /**
     * Fetches wallet from API and updates local cache.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object refreshWallet(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<com.example.arodonnanaijawhot.data.model.WalletEntity>> $completion) {
        return null;
    }
    
    /**
     * Gets wallet from local cache.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getWallet(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<com.example.arodonnanaijawhot.data.model.WalletEntity>> $completion) {
        return null;
    }
    
    /**
     * Gets wallet as a Flow for reactive updates.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.arodonnanaijawhot.data.model.WalletEntity> getWalletFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    /**
     * Initiates a fiat deposit.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object initiateFiatDeposit(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentMethod, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Gets crypto deposit address for a given cryptocurrency.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCryptoDepositAddress(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String cryptocurrency, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Initiates a withdrawal.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object initiateWithdrawal(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String destinationAddress, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Gets transaction history for a user.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTransactionHistory(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<? extends java.util.List<com.example.arodonnanaijawhot.data.model.TransactionEntity>>> $completion) {
        return null;
    }
    
    /**
     * Gets transaction history as a Flow.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.arodonnanaijawhot.data.model.TransactionEntity>> getTransactionHistoryFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, int limit) {
        return null;
    }
}