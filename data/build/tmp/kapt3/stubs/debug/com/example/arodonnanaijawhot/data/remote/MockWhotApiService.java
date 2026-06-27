package com.example.arodonnanaijawhot.data.remote;

/**
 * A mock implementation of [WhotApiService] for local testing and development.
 * This avoids "unable to resolve host" errors when no backend is available.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0011J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\'2\u0006\u0010\u0007\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020+2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020/2\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\'2\u0006\u0010\u0007\u001a\u000202H\u0096@\u00a2\u0006\u0002\u00103J\u001e\u00104\u001a\u0002052\u0006\u0010\u0007\u001a\u0002062\u0006\u0010\t\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u00107\u00a8\u00068"}, d2 = {"Lcom/example/arodonnanaijawhot/data/remote/MockWhotApiService;", "Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "()V", "getCryptoDepositAddress", "Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressResponse;", "userId", "", "request", "Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressRequest;", "token", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLeaderboard", "Lcom/example/arodonnanaijawhot/data/remote/LeaderboardResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMatchmakingStatus", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingStatusResponse;", "queueId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "Lcom/example/arodonnanaijawhot/data/remote/TransactionHistoryResponse;", "getWallet", "Lcom/example/arodonnanaijawhot/data/remote/WalletResponse;", "initiateFiatDeposit", "Lcom/example/arodonnanaijawhot/data/remote/DepositResponse;", "Lcom/example/arodonnanaijawhot/data/remote/DepositRequest;", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/DepositRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiateWithdrawal", "Lcom/example/arodonnanaijawhot/data/remote/WithdrawalResponse;", "Lcom/example/arodonnanaijawhot/data/remote/WithdrawalRequest;", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/WithdrawalRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinMatchmakingQueue", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingResponse;", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/MatchmakingRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockStakeAmount", "Lcom/example/arodonnanaijawhot/data/remote/LockStakeResponse;", "Lcom/example/arodonnanaijawhot/data/remote/LockStakeRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/LockStakeRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/example/arodonnanaijawhot/data/remote/AuthResponse;", "Lcom/example/arodonnanaijawhot/data/remote/LoginRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "Lcom/example/arodonnanaijawhot/data/remote/TokenResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settleStake", "Lcom/example/arodonnanaijawhot/data/remote/SettleStakeResponse;", "Lcom/example/arodonnanaijawhot/data/remote/SettleStakeRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/SettleStakeRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signUp", "Lcom/example/arodonnanaijawhot/data/remote/SignUpRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/SignUpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitGameResult", "Lcom/example/arodonnanaijawhot/data/remote/GameResultResponse;", "Lcom/example/arodonnanaijawhot/data/remote/GameResultRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/GameResultRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class MockWhotApiService implements com.example.arodonnanaijawhot.data.remote.WhotApiService {
    
    public MockWhotApiService() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object signUp(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.SignUpRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.AuthResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object login(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.AuthResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refreshToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.TokenResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getWallet(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.WalletResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object initiateFiatDeposit(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.DepositRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.DepositResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCryptoDepositAddress(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.CryptoAddressRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.CryptoAddressResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object initiateWithdrawal(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WithdrawalRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.WithdrawalResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getTransactionHistory(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.TransactionHistoryResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object lockStakeAmount(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.LockStakeRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.LockStakeResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object settleStake(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.SettleStakeRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.SettleStakeResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object joinMatchmakingQueue(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.MatchmakingRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.MatchmakingResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getMatchmakingStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String queueId, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.MatchmakingStatusResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object submitGameResult(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.GameResultRequest request, @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.GameResultResponse> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getLeaderboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.LeaderboardResponse> $completion) {
        return null;
    }
}