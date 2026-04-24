package com.kiri_in.feature.profile.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kiri_in.core.designsystem.components.PremiumButton
import com.kiri_in.core.designsystem.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uriHandler = LocalUriHandler.current
    var showAboutDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ACCOUNT_SETTINGS", style = KiriTypography.labelLarge) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = VelvetBlack,
                    titleContentColor = ShowroomWhite
                )
            )
        },
        containerColor = VelvetBlack
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "MANAGE_SYSTEM_PROFILE_AND_INTEL_TIERS",
                style = KiriTypography.labelSmall,
                color = SilverMist
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Profile Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkGray),
                border = BorderStroke(1.dp, SilverMist.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .background(Brush.linearGradient(listOf(VelvetBlack, DarkGray)), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "JS",
                                style = KiriTypography.headlineLarge.copy(color = ShowroomWhite, fontSize = 32.sp)
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))
                        Column {
                            Text(
                                text = "JOHN_SMITH",
                                style = KiriTypography.labelLarge,
                                color = ShowroomWhite
                            )
                            Text(
                                text = "john.smith@example.com",
                                style = KiriTypography.bodySmall,
                                color = SilverMist
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                color = ShowroomWhite.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(4.dp),
                                border = BorderStroke(1.dp, ShowroomWhite)
                            ) {
                                Text(
                                    text = "PREMIUM_TIER",
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                    style = KiriTypography.labelSmall.copy(color = ShowroomWhite)
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // App Management Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = DarkGray),
                border = BorderStroke(1.dp, SilverMist.copy(alpha = 0.1f))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "SYSTEM_CONTROL", 
                        style = KiriTypography.labelMedium.copy(color = SilverMist),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    SettingsRow(
                        title = "MY_ORDERS",
                        description = "View and manage your recent transactions.",
                        onClick = { },
                        icon = Icons.Default.ShoppingCart
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = SilverMist.copy(alpha = 0.1f))

                    SettingsRow(
                        title = "ABOUT_KIRI_IN",
                        description = "Platform version and organization details.",
                        onClick = { showAboutDialog = true },
                        icon = Icons.Default.Info
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = SilverMist.copy(alpha = 0.1f))

                    SettingsRow(
                        title = "HELP_AND_SUPPORT",
                        description = "Access documentation or contact support.",
                        onClick = { uriHandler.openUri("https://kiri-in.example/support") },
                        icon = Icons.Default.Help
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = SilverMist.copy(alpha = 0.1f))

                    SettingsRow(
                        title = "PRIVACY_POLICY",
                        description = "Data management and security protocols.",
                        onClick = { uriHandler.openUri("https://kiri-in.example/privacy") },
                        icon = Icons.Default.Lock
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            PremiumButton(
                text = "TERMINATE_SESSION // LOGOUT",
                onClick = onLogoutClick,
                containerColor = Color.Transparent,
                contentColor = SilverMist
            )
        }
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            containerColor = DarkGray,
            titleContentColor = ShowroomWhite,
            textContentColor = SilverMist,
            title = { Text("SYSTEM_SPECIFICATIONS", style = KiriTypography.labelLarge) },
            text = {
                Column {
                    Text("VERSION: 1.0.0 (STABLE)", style = KiriTypography.bodySmall)
                    Text("DEVELOPER: KIRI_ORG", style = KiriTypography.bodySmall)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("High-performance e-commerce engine optimized for low-latency distribution.", style = KiriTypography.bodySmall)
                }
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("ACKNOWLEDGE", color = ShowroomWhite)
                }
            }
        )
    }
}

@Composable
fun SettingsRow(
    title: String,
    description: String,
    onClick: () -> Unit,
    icon: ImageVector,
    contentColor: Color = ShowroomWhite
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = KiriTypography.labelLarge, color = contentColor)
            Text(description, style = KiriTypography.bodySmall, color = SilverMist)
        }
        Icon(icon, contentDescription = null, tint = contentColor.copy(alpha = 0.6f), modifier = Modifier.size(20.dp))
    }
}
