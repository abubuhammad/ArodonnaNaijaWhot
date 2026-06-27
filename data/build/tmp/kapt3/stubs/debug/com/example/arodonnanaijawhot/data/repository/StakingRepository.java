package com.example.arodonnanaijawhot.data.repository;

/**
 * Repository for staking operations.
 * Handles escrow locking and stake settlement.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J4\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\rJB\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/example/arodonnanaijawhot/data/repository/StakingRepository;", "", "apiService", "Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "(Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;)V", "lockStake", "Lcom/example/arodonnanaijawhot/core/util/Result;", "", "gameSessionId", "amount", "", "currency", "token", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settleStake", "escrowId", "winnerId", "loserIds", "", "proof", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class StakingRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.remote.WhotApiService apiService = null;
    
    public StakingRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService) {
        super();
    }
    
    /**
     * Locks stake amount in escrow.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object lockStake(@org.jetbrains.annotations.NotNull()
    java.lang.String gameSessionId, double amount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Settles stake after game completion.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object settleStake(@org.jetbrains.annotations.NotNull()
    java.lang.String escrowId, @org.jetbrains.annotations.NotNull()
    java.lang.String winnerId, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> loserIds, @org.jetbrains.annotations.NotNull()
    java.lang.String proof, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.Double>> $completion) {
        return null;
    }
}