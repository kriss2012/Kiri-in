package com.kiri_in.feature.orders.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import com.kiri_in.core.designsystem.components.PremiumButton
import com.kiri_in.core.designsystem.theme.*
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
            .background(VelvetBlack)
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
                tint = ShowroomWhite,
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "TRANSACTION_VERIFIED",
                style = KiriTypography.headlineMedium,
                color = ShowroomWhite
            )

            Text(
                text = "Registry confirmed. Inventory allocated for distribution.",
                style = KiriTypography.bodySmall,
                color = SilverMist,
                modifier = Modifier.padding(top = 16.dp)
            )

            Spacer(modifier = Modifier.height(64.dp))

            PremiumButton(
                text = "RETURN_TO_CATALOG",
                onClick = onContinueShopping
            )
        }
    }
}
