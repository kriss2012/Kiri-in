package com.kiri.in

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main Application class for Kiri-in.
 * Rebranded from ShopifyApplication for Play Store compliance and brand identity.
 */
@HiltAndroidApp
class KiriApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize analytics, logging, or other premium SDKs here
    }
}
