package com.shopify.modular.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ShopifyGreenPrimary,
    secondary = DeepIndigo,
    tertiary = PremiumGold,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.White,
    onBackground = DarkTextPrimary,
    onSurface = DarkTextPrimary,
    onSecondary = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = ShopifyGreenPrimary,
    secondary = DeepIndigo,
    tertiary = PremiumGold,
    background = ShopifyWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = ShopifyBlack,
    onSurface = ShopifyBlack,
    onSecondary = Color.White
)

@Composable
fun ShopifyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ShopifyTypography,
        content = content
    )
}
