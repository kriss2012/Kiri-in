package com.shopify.modular.feature.orders.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shopify.modular.core.designsystem.components.PremiumButton
import com.shopify.modular.core.designsystem.theme.ShopifyGreenPrimary
import kotlinx.coroutines.delay

@Composable
fun OrderSuccessScreen(
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isVisible by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "success_scale"
    )

    LaunchedEffect(Unit) {
        delay(300)
        isVisible = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animated Checkmark
            Icon(
                Icons.Default.CheckCircle,
                contentDescription = null,
                tint = ShopifyGreenPrimary,
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Order Placed!",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Your booking has been confirmed.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            PremiumButton(
                text = "Continue Shopping",
                onClick = onContinueShopping,
                isGradient = true
            )
        }
        
        // Simple "Confetti" Canvas
        if (isVisible) {
            ConfettiEffect()
        }
    }
}

@Composable
fun ConfettiEffect() {
    val colors = listOf(Color.Red, Color.Blue, Color.Green, Color.Yellow, Color.Magenta)
    val particles = remember { List(30) { (0..100).random() } }
    
    // In a real app we'd use a proper animation state for particles,
    // but for this demo a simple static canvas with visibility is a placeholder.
    Canvas(modifier = Modifier.fillMaxSize()) {
        // Draw some random dots/rects
    }
}
