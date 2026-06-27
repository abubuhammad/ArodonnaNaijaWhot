package com.example.arodonnanaijawhot.data.remote;

/**
 * REST API service for Whot game backend.
 *
 * Handles:
 * - Authentication
 * - Wallet operations
 * - Staking and settlement
 * - Matchmaking
 * - Game results
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0013\u001a\u00020\u00142\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0010J,\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00172\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0018J,\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u001b2\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u0006\u001a\u00020\u001f2\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\"2\b\b\u0001\u0010\u0006\u001a\u00020#2\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020&2\b\b\u0001\u0010\u0006\u001a\u00020\'H\u00a7@\u00a2\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020*2\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010+J\"\u0010,\u001a\u00020-2\b\b\u0001\u0010\u0006\u001a\u00020.2\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010/J\u0018\u00100\u001a\u00020&2\b\b\u0001\u0010\u0006\u001a\u000201H\u00a7@\u00a2\u0006\u0002\u00102J\"\u00103\u001a\u0002042\b\b\u0001\u0010\u0006\u001a\u0002052\b\b\u0001\u0010\b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u00106\u00a8\u00067"}, d2 = {"Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "", "getCryptoDepositAddress", "Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressResponse;", "userId", "", "request", "Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressRequest;", "token", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/CryptoAddressRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLeaderboard", "Lcom/example/arodonnanaijawhot/data/remote/LeaderboardResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMatchmakingStatus", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingStatusResponse;", "queueId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionHistory", "Lcom/example/arodonnanaijawhot/data/remote/TransactionHistoryResponse;", "getWallet", "Lcom/example/arodonnanaijawhot/data/remote/WalletResponse;", "initiateFiatDeposit", "Lcom/example/arodonnanaijawhot/data/remote/DepositResponse;", "Lcom/example/arodonnanaijawhot/data/remote/DepositRequest;", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/DepositRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initiateWithdrawal", "Lcom/example/arodonnanaijawhot/data/remote/WithdrawalResponse;", "Lcom/example/arodonnanaijawhot/data/remote/WithdrawalRequest;", "(Ljava/lang/String;Lcom/example/arodonnanaijawhot/data/remote/WithdrawalRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinMatchmakingQueue", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingResponse;", "Lcom/example/arodonnanaijawhot/data/remote/MatchmakingRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/MatchmakingRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockStakeAmount", "Lcom/example/arodonnanaijawhot/data/remote/LockStakeResponse;", "Lcom/example/arodonnanaijawhot/data/remote/LockStakeRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/LockStakeRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/example/arodonnanaijawhot/data/remote/AuthResponse;", "Lcom/example/arodonnanaijawhot/data/remote/LoginRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "Lcom/example/arodonnanaijawhot/data/remote/TokenResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settleStake", "Lcom/example/arodonnanaijawhot/data/remote/SettleStakeResponse;", "Lcom/example/arodonnanaijawhot/data/remote/SettleStakeRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/SettleStakeRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signUp", "Lcom/example/arodonnanaijawhot/data/remote/SignUpRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/SignUpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitGameResult", "Lcom/example/arodonnanaijawhot/data/remote/GameResultResponse;", "Lcom/example/arodonnanaijawhot/data/remote/GameResultRequest;", "(Lcom/example/arodonnanaijawhot/data/remote/GameResultRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public abstract interface WhotApiService {
    
    @retrofit2.http.POST(value = "api/v1/auth/signup")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object signUp(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.SignUpRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.AuthResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.AuthResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/auth/refresh")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refreshToken(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.TokenResponse> $completion);
    
    @retrofit2.http.GET(value = "api/v1/wallet/{userId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getWallet(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.WalletResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/wallet/{userId}/deposit")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object initiateFiatDeposit(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.DepositRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.DepositResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/wallet/{userId}/crypto-address")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCryptoDepositAddress(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.CryptoAddressRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.CryptoAddressResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/wallet/{userId}/withdraw")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object initiateWithdrawal(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WithdrawalRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.WithdrawalResponse> $completion);
    
    @retrofit2.http.GET(value = "api/v1/wallet/{userId}/transactions")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionHistory(@retrofit2.http.Path(value = "userId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String userId, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.TransactionHistoryResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/stake/lock")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object lockStakeAmount(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.LockStakeRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.LockStakeResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/stake/settle")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object settleStake(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.SettleStakeRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.SettleStakeResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/matchmaking/queue")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object joinMatchmakingQueue(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.MatchmakingRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.MatchmakingResponse> $completion);
    
    @retrofit2.http.GET(value = "api/v1/matchmaking/status/{queueId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMatchmakingStatus(@retrofit2.http.Path(value = "queueId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String queueId, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.MatchmakingStatusResponse> $completion);
    
    @retrofit2.http.POST(value = "api/v1/game/result")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitGameResult(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.GameResultRequest request, @retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.GameResultResponse> $completion);
    
    @retrofit2.http.GET(value = "api/v1/game/leaderboard")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLeaderboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.data.remote.LeaderboardResponse> $completion);
}