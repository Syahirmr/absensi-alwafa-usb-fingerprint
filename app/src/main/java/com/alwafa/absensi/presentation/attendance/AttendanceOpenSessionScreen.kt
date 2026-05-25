package com.alwafa.absensi.presentation.attendance

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun AttendanceOpenSessionScreen(
    onOpenSessionClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
) {
    val selectedRoute = when (bottomNavMode) {
        AppBottomNavMode.ADMIN -> AppRoutes.ADMIN_DASHBOARD
        AppBottomNavMode.OPERATOR -> AppRoutes.OPERATOR_ATTENDANCE_OPEN_SESSION
    }

    AppScreenScaffold(
        selectedRoute = selectedRoute,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = bottomNavMode,
    ) {
        Text(text = "Buka Sesi Absensi", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)

        AppInfoCard {
            Text(text = "Ngaji Subuh", color = AppColors.TextPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(text = "Waktu: 05:00 - 06:00", color = AppColors.TextSecondary)
            Text(text = "Tipe: Harian", color = AppColors.TextSecondary)
            Text(text = "Tanggal: 24 Mei 2026", color = AppColors.TextSecondary)
            Text(text = "Peserta scope: Putra", color = AppColors.TextSecondary)
            Text(text = "Lokasi: Masjid Ma'had Alwafa", color = AppColors.TextSecondary)
            Text(text = "Device scope: Putra", color = AppColors.TextSecondary)
        }

        AppInfoCard {
            Text(text = "Perangkat", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "MAHAD-PUTRA-01", color = AppColors.AccentGreen, fontWeight = FontWeight.SemiBold)
            Text(text = "Status: Terhubung", color = AppColors.TextSecondary)
        }

        AppPrimaryButton(text = "Buka Sesi", onClick = onOpenSessionClick)
    }
}
