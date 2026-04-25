package com.kiri_in.feature.auth.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kiri_in.core.designsystem.components.PremiumButton
import com.kiri_in.core.designsystem.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onSignupClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "KIRI_IN",
                style = KiriTypography.displayLarge.copy(fontSize = 48.sp),
                color = ShowroomWhite,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Text(
                text = "SYSTEM_AUTHENTICATION_REQUIRED",
                style = KiriTypography.labelSmall,
                color = SilverMist,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("EMAIL_IDENTITY", style = KiriTypography.labelSmall) },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                shape = MaterialTheme.shapes.small,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = ShowroomWhite,
                    unfocusedBorderColor = SilverMist.copy(alpha = 0.3f),
                    focusedLabelColor = ShowroomWhite,
                    unfocusedLabelColor = SilverMist,
                    cursorColor = ShowroomWhite
                ),
                textStyle = KiriTypography.bodyMedium.copy(color = ShowroomWhite)
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("ACCESS_KEY", style = KiriTypography.labelSmall) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
                shape = MaterialTheme.shapes.small,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = ShowroomWhite,
                    unfocusedBorderColor = SilverMist.copy(alpha = 0.3f),
                    focusedLabelColor = ShowroomWhite,
                    unfocusedLabelColor = SilverMist,
                    cursorColor = ShowroomWhite
                ),
                textStyle = KiriTypography.bodyMedium.copy(color = ShowroomWhite)
            )

            PremiumButton(
                text = "INITIATE_SESSION",
                onClick = onLoginSuccess
            )

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(
                onClick = onSignupClick
            ) {
                Text(
                    text = "CREATE_NEW_IDENTITY",
                    style = KiriTypography.labelSmall,
                    color = SilverMist
                )
            }
        }
    }
}
