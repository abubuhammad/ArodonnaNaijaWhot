package com.example.arodonnanaijawhot.presentation.di

import android.content.Context
import com.example.arodonnanaijawhot.presentation.service.AssetPreferences
import com.example.arodonnanaijawhot.presentation.service.AudioManager
import com.example.arodonnanaijawhot.presentation.service.CardSkinManager
import com.example.arodonnanaijawhot.presentation.service.TextToSpeechService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing asset management services
 */
@Module
@InstallIn(SingletonComponent::class)
object AssetModule {
    
    @Provides
    @Singleton
    fun provideAssetPreferences(
        @ApplicationContext context: Context
    ): AssetPreferences = AssetPreferences(context)
    
    @Provides
    @Singleton
    fun provideAudioManager(
        @ApplicationContext context: Context,
        assetPreferences: AssetPreferences
    ): AudioManager {
        return AudioManager(context).apply {
            setAudioEnabled(assetPreferences.isAudioEnabled())
        }
    }
    
    @Provides
    @Singleton
    fun provideCardSkinManager(
        @ApplicationContext context: Context,
        assetPreferences: AssetPreferences
    ): CardSkinManager {
        return CardSkinManager(context).apply {
            setSkin(assetPreferences.getCardSkin())
        }
    }

    @Provides
    @Singleton
    fun provideTextToSpeechService(
        @ApplicationContext context: Context
    ): TextToSpeechService = TextToSpeechService(context)
}
