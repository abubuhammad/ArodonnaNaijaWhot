package com.example.arodonnanaijawhot

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

/**
 * Application class for dependency injection and initialization.
 */
@HiltAndroidApp
class WhotApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialize Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        Timber.d("WhotApplication initialized")
    }
}
