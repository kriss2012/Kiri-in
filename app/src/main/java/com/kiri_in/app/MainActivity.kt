package com.kiri_in.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.kiri_in.app.ui.MainApp
import com.kiri_in.core.designsystem.theme.KiriInTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KiriInTheme {
                MainApp()
            }
        }
    }
}
