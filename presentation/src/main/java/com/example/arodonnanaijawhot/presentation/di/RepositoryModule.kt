package com.example.arodonnanaijawhot.presentation.di

import android.content.Context
import androidx.room.Room
import com.example.arodonnanaijawhot.BuildConfig
import com.example.arodonnanaijawhot.data.local.WhotDatabase
import com.example.arodonnanaijawhot.data.remote.WhotApiService
import com.example.arodonnanaijawhot.data.remote.MockWhotApiService
import com.example.arodonnanaijawhot.data.remote.SocketIOService
import com.example.arodonnanaijawhot.data.repository.AuthRepository
import com.example.arodonnanaijawhot.data.repository.WalletRepository
import com.example.arodonnanaijawhot.data.repository.StakingRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import timber.log.Timber
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    private val BASE_URL = BuildConfig.BASE_URL
    private val SOCKET_URL = BuildConfig.SOCKET_URL

    @Singleton
    @Provides
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor { message ->
            Timber.tag("OkHttp").d(message)
        }.apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Singleton
    @Provides
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun provideWhotApiService(retrofit: Retrofit): WhotApiService {
        // Return Mock implementation for now to avoid "unable to resolve host" errors
        return MockWhotApiService()
    }

    @Singleton
    @Provides
    fun provideSocketIOService(): SocketIOService {
        return SocketIOService(SOCKET_URL)
    }

    @Singleton
    @Provides
    fun provideWhotDatabase(
        @ApplicationContext context: Context,
    ): WhotDatabase {
        return Room.databaseBuilder(
            context,
            WhotDatabase::class.java,
            WhotDatabase.DATABASE_NAME,
        ).build()
    }

    @Singleton
    @Provides
    fun provideAuthRepository(
        apiService: WhotApiService,
        database: WhotDatabase,
    ): AuthRepository {
        return AuthRepository(apiService, database.userDao())
    }

    @Singleton
    @Provides
    fun provideWalletRepository(
        apiService: WhotApiService,
        database: WhotDatabase,
    ): WalletRepository {
        return WalletRepository(apiService, database.walletDao(), database.transactionDao())
    }

    @Singleton
    @Provides
    fun provideStakingRepository(
        apiService: WhotApiService,
    ): StakingRepository {
        return StakingRepository(apiService)
    }
}
