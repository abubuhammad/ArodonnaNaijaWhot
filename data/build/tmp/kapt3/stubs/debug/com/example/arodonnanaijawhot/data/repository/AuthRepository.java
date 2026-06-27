package com.example.arodonnanaijawhot.data.repository;

/**
 * Repository for authentication operations.
 * Bridges between local and remote data sources.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e2\u0006\u0010\n\u001a\u00020\u000bJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0012J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/example/arodonnanaijawhot/data/repository/AuthRepository;", "", "apiService", "Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "userDao", "Lcom/example/arodonnanaijawhot/data/local/UserDao;", "(Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;Lcom/example/arodonnanaijawhot/data/local/UserDao;)V", "getUser", "Lcom/example/arodonnanaijawhot/core/util/Result;", "Lcom/example/arodonnanaijawhot/data/model/UserEntity;", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFlow", "Lkotlinx/coroutines/flow/Flow;", "login", "email", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signUp", "displayName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class AuthRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.remote.WhotApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.arodonnanaijawhot.data.local.UserDao userDao = null;
    
    public AuthRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.local.UserDao userDao) {
        super();
    }
    
    /**
     * Signs up a new user.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object signUp(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Logs in an existing user.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Gets the current user by ID.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.arodonnanaijawhot.core.util.Result<com.example.arodonnanaijawhot.data.model.UserEntity>> $completion) {
        return null;
    }
    
    /**
     * Gets the current user as a Flow for reactive updates.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.arodonnanaijawhot.data.model.UserEntity> getUserFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
}