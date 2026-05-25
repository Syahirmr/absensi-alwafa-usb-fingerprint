package com.alwafa.absensi.presentation.fingerprint

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun FingerprintEnrollSuccessScreen(
    onEnrollAnotherClick: () -> Unit,
    onBackToDetailClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_STUDENTS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "✓", color = AppColors.AccentGreen, fontSize = 72.sp, fontWeight = FontWeight.Bold)
        Text(
            text = "Berhasil! Fingerprint berhasil didaftarkan",
            color = AppColors.TextPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
        )

        AppInfoCard {
            DetailRow("Nama", "Ahmad Fauzan")
            DetailRow("Jari", "Telunjuk Kanan")
            DetailRow("Template ID", "TPL-240701-R2")
            DetailRow("Device", "MAHAD-PUTRA-01")
            DetailRow("Waktu", "24 Mei 2026, 05:12")
        }

        AppPrimaryButton(text = "Enroll Jari Lain", onClick = onEnrollAnotherClick)
        OutlinedButton(onClick = onBackToDetailClick) {
            Text(text = "Kembali ke Detail")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(horizontalArrangement = Arrangement.SpaceBetween) {
        Text(modifier = Modifier.weight(1f), text = label, color = AppColors.TextSecondary)
        Text(modifier = Modifier.weight(1f), text = value, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
    }
}
