package com.kiri_in.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ShowroomWhite,
    secondary = SilverMist,
    tertiary = DarkGray,
    background = VelvetBlack,
    surface = VelvetBlack,
    onPrimary = VelvetBlack,
    onSecondary = VelvetBlack,
    onTertiary = ShowroomWhite,
    onBackground = ShowroomWhite,
    onSurface = ShowroomWhite,
    error = SilverMist
)

private val LightColorScheme = DarkColorScheme // Bugatti is monochromatic

@Composable
fun KiriInTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme // Always use Bugatti dark theme for premium feel

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KiriTypography,
        content = content
    )
}
