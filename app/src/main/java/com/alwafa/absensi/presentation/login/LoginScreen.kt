package com.alwafa.absensi.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.theme.AppColors

enum class LoginRole {
    OPERATOR,
    ADMIN,
}

@Composable
fun LoginScreen(onLoginClick: (LoginRole) -> Unit) {
    var selectedRole by remember { mutableStateOf(LoginRole.OPERATOR) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "ALWAFA ATTEND",
                color = AppColors.PrimaryDark,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Sistem Absensi Kegiatan Santri",
                color = AppColors.TextSecondary,
            )
        }

        AppInfoCard {
            Text(
                text = if (selectedRole == LoginRole.OPERATOR) "Login Operator" else "Login Admin",
                color = AppColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp),
                text = "Pilih role untuk masuk ke prototype",
                color = AppColors.TextSecondary,
            )

            androidx.compose.foundation.layout.Row(
                modifier = Modifier.padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilterChip(
                    selected = selectedRole == LoginRole.OPERATOR,
                    onClick = { selectedRole = LoginRole.OPERATOR },
                    label = { Text(text = "Operator") },
                )
                FilterChip(
                    selected = selectedRole == LoginRole.ADMIN,
                    onClick = { selectedRole = LoginRole.ADMIN },
                    label = { Text(text = "Admin") },
                )
            }

            if (selectedRole == LoginRole.ADMIN) {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    value = "",
                    onValueChange = {},
                    label = { Text(text = "Username / Email") },
                    placeholder = { Text(text = "admin@alwafa.local") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = AppColors.Card,
                        unfocusedContainerColor = AppColors.Card,
                        focusedIndicatorColor = AppColors.Primary,
                        unfocusedIndicatorColor = AppColors.Border,
                    ),
                )
            }

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = "",
                onValueChange = {},
                label = { Text(text = "PIN / Password") },
                placeholder = { Text(text = "Masukkan PIN") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = AppColors.Card,
                    unfocusedContainerColor = AppColors.Card,
                    focusedIndicatorColor = AppColors.Primary,
                    unfocusedIndicatorColor = AppColors.Border,
                ),
            )
            AppPrimaryButton(
                modifier = Modifier.padding(top = 16.dp),
                text = "Masuk",
                onClick = { onLoginClick(selectedRole) },
            )
        }

        AppInfoCard {
            Text(
                text = "Status Perangkat",
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                modifier = Modifier.padding(top = 8.dp),
                text = "USB belum terhubung",
                color = AppColors.WarningOrange,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                modifier = Modifier.padding(top = 4.dp),
                text = "Belum Terhubung",
                color = AppColors.TextSecondary,
            )
        }

        Text(
            text = "v1.0.0",
            color = AppColors.TextSecondary,
            fontSize = 12.sp,
        )
    }
}
