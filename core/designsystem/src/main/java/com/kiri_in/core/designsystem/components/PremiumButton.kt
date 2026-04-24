package com.kiri_in.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kiri_in.core.designsystem.theme.KiriTypography

@Composable
fun PremiumButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isGradient: Boolean = false,
    containerColor: Color? = null,
    contentColor: Color? = null
) {
    val finalContainerColor = containerColor ?: MaterialTheme.colorScheme.primary
    val finalContentColor = contentColor ?: MaterialTheme.colorScheme.onPrimary

    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = finalContainerColor,
            contentColor = finalContentColor
        ),
        border = if (finalContainerColor == Color.Transparent) BorderStroke(1.dp, finalContentColor.copy(alpha = 0.5f)) else null,
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        Text(
            text = text.uppercase(),
            style = KiriTypography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}
