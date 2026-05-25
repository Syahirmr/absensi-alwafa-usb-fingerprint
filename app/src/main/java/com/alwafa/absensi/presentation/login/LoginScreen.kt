package com.alwafa.absensi.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun LoginScreen(onLoginClick: () -> Unit) {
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
                text = "Login Operator",
                color = AppColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp),
                text = "Masuk sebagai admin Ma'had Alwafa",
                color = AppColors.TextSecondary,
            )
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
                onClick = onLoginClick,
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
