package com.shopify.modular.feature.splash.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shopify.modular.core.designsystem.theme.PremiumGradient
import com.shopify.modular.core.designsystem.theme.ShopifyWhite
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onTimeout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "logo_pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val splashAlpha = remember { Animatable(0f) }
    val madeIconAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        splashAlpha.animateTo(1f, animationSpec = tween(1500))
        delay(500)
        madeIconAlpha.animateTo(1f, animationSpec = tween(1000))
        delay(1000)
        onTimeout()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(com.shopify.modular.core.designsystem.theme.SplashGradient)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            // Main Logo
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .scale(scale)
                    .alpha(splashAlpha.value),
                contentAlignment = Alignment.Center
            ) {
                // We assume R.drawable.kiri_logo exists in the designsystem module
                Image(
                    painter = painterResource(id = com.shopify.modular.core.designsystem.R.drawable.kiri_logo),
                    contentDescription = "Kiri-in Logo",
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Kiri-in",
                style = MaterialTheme.typography.displayLarge,
                brush = Brush.linearGradient(com.shopify.modular.core.designsystem.theme.KiriBrandGradient),
                fontWeight = FontWeight.Black,
                modifier = Modifier.alpha(splashAlpha.value)
            )

            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Premium E-Commerce",
                style = MaterialTheme.typography.bodyLarge,
                color = com.shopify.modular.core.designsystem.theme.KiriGray,
                modifier = Modifier.alpha(splashAlpha.value)
            )
        }

        // Footer: Made in India Badge
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 64.dp)
                .alpha(madeIconAlpha.value),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = com.shopify.modular.core.designsystem.R.drawable.made_in_india),
                contentDescription = "Made in India",
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Made with Pride",
                style = MaterialTheme.typography.labelSmall,
                color = com.shopify.modular.core.designsystem.theme.KiriGray
            )
        }
    }
}
