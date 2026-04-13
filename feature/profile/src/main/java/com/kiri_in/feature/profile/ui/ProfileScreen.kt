package com.kiri_in.feature.profile.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kiri_in.core.designsystem.components.PremiumButton
import com.kiri_in.core.designsystem.components.KiriCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile Picture Placeholder
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "JS",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("John Smith", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("john.smith@example.com", color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(32.dp))

            val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current

            var showAboutDialog by remember { mutableStateOf(false) }

            KiriProfileCard {
                Column {
                    ProfileMenuItem(text = "My Orders", icon = Icons.Default.Settings)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    ProfileMenuItem(
                        text = "About Kiri-in",
                        onClick = { showAboutDialog = true }
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    ProfileMenuItem(
                        text = "Privacy Policy",
                        onClick = { uriHandler.openUri("https://kiri-in.example/privacy") }
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    ProfileMenuItem(
                        text = "Terms of Service",
                        onClick = { uriHandler.openUri("https://kiri-in.example/terms") }
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    ProfileMenuItem(
                        text = "Help & Support",
                        onClick = { uriHandler.openUri("https://kiri-in.example/support") }
                    )
                }
            }

            if (showAboutDialog) {
                AlertDialog(
                    onDismissRequest = { showAboutDialog = false },
                    title = { Text("About Kiri-in") },
                    text = {
                        Column {
                            Text("Version: 1.0.0")
                            Text("Developed by Kiri Org")
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Premium E-Commerce Platform designed for India.")
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showAboutDialog = false }) {
                            Text("Close")
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            
            Text(
                text = "Version 1.0.0 (Kiri-in)",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            PremiumButton(
                text = "Logout",
                onClick = onLogoutClick
            )
        }
    }
}

@Composable
fun ProfileMenuItem(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    onClick: () -> Unit = {}
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = androidx.compose.material.icons.filled.KeyboardArrowRight,
                contentDescription = "Navigate to $text",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun KiriProfileCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}
