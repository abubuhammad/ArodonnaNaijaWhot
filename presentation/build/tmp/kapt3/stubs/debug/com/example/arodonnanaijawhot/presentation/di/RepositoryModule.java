package com.example.arodonnanaijawhot.presentation.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000fH\u0007J\u0012\u0010\u0019\u001a\u00020\u000b2\b\b\u0001\u0010\u001a\u001a\u00020\u001bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/di/RepositoryModule;", "", "()V", "BASE_URL", "", "SOCKET_URL", "provideAuthRepository", "Lcom/example/arodonnanaijawhot/data/repository/AuthRepository;", "apiService", "Lcom/example/arodonnanaijawhot/data/remote/WhotApiService;", "database", "Lcom/example/arodonnanaijawhot/data/local/WhotDatabase;", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "provideRetrofit", "Lretrofit2/Retrofit;", "okHttpClient", "provideSocketIOService", "Lcom/example/arodonnanaijawhot/data/remote/SocketIOService;", "provideStakingRepository", "Lcom/example/arodonnanaijawhot/data/repository/StakingRepository;", "provideWalletRepository", "Lcom/example/arodonnanaijawhot/data/repository/WalletRepository;", "provideWhotApiService", "retrofit", "provideWhotDatabase", "context", "Landroid/content/Context;", "presentation_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class RepositoryModule {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL = "https://api.whotgame.com/";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String SOCKET_URL = "https://api.whotgame.com/";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.arodonnanaijawhot.presentation.di.RepositoryModule INSTANCE = null;
    
    private RepositoryModule() {
        super();
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient() {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final retrofit2.Retrofit provideRetrofit(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient okHttpClient) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.remote.WhotApiService provideWhotApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.remote.SocketIOService provideSocketIOService() {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.local.WhotDatabase provideWhotDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.repository.AuthRepository provideAuthRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.local.WhotDatabase database) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.repository.WalletRepository provideWalletRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService, @org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.local.WhotDatabase database) {
        return null;
    }
    
    @javax.inject.Singleton()
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.example.arodonnanaijawhot.data.repository.StakingRepository provideStakingRepository(@org.jetbrains.annotations.NotNull()
    com.example.arodonnanaijawhot.data.remote.WhotApiService apiService) {
        return null;
    }
}