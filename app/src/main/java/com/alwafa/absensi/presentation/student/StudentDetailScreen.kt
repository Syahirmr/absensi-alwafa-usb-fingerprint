package com.alwafa.absensi.presentation.student

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AssistChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun StudentDetailScreen(
    onEnrollFingerprintClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_STUDENTS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Detail Santri", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)

        AppInfoCard {
            Text(text = "Ahmad Fauzan", color = AppColors.TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(text = "Kelas 7A | Aktif", color = AppColors.AccentGreen, fontWeight = FontWeight.SemiBold)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Info", "Fingerprint (2)", "Riwayat Absensi").forEach { label ->
                AssistChip(onClick = {}, label = { Text(text = label) })
            }
        }

        AppInfoCard {
            StudentInfoRow("NIS", "240701")
            StudentInfoRow("Nama Lengkap", "Ahmad Fauzan")
            StudentInfoRow("Kelas", "7A")
            StudentInfoRow("Jenis Kelamin", "Putra")
            StudentInfoRow("Tanggal Lahir", "12 Januari 2012")
            StudentInfoRow("Status", "Aktif")
            StudentInfoRow("Catatan", "Santri reguler")
            StudentInfoRow("Tanggal Dibuat", "24 Mei 2026")
        }

        AppPrimaryButton(text = "Enroll Fingerprint", onClick = onEnrollFingerprintClick)
        OutlinedButton(onClick = {}) {
            Text(text = "Nonaktifkan Santri", color = AppColors.ErrorRed)
        }
    }
}

@Composable
private fun StudentInfoRow(label: String, value: String) {
    Row(horizontalArrangement = Arrangement.SpaceBetween) {
        Text(modifier = Modifier.weight(1f), text = label, color = AppColors.TextSecondary)
        Text(modifier = Modifier.weight(1f), text = value, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
    }
}
