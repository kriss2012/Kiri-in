package com.shopify.modular.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = KiriEmerald,
    secondary = KiriIndigo,
    tertiary = KiriGold,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.White,
    onBackground = DarkTextPrimary,
    onSurface = DarkTextPrimary,
    onSecondary = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = KiriEmerald,
    secondary = KiriIndigo,
    tertiary = KiriGold,
    background = KiriWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = KiriNavy,
    onSurface = KiriNavy,
    onSecondary = Color.White
)

@Composable
fun KiriInTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KiriTypography,
        content = content
    )
}
