package com.alwafa.absensi.presentation.attendance

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.components.AppStatCard
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun AttendanceSessionScreen(
    onBottomNavClick: (String) -> Unit,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
) {
    val selectedRoute = when (bottomNavMode) {
        AppBottomNavMode.ADMIN -> AppRoutes.ADMIN_ATTENDANCE_OPEN_SESSION
        AppBottomNavMode.OPERATOR -> AppRoutes.OPERATOR_ATTENDANCE_OPEN_SESSION
    }

    AppScreenScaffold(
        selectedRoute = selectedRoute,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = bottomNavMode,
    ) {
        Text(
            text = "Sesi Berjalan",
            color = AppColors.TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        AppInfoCard {
            Text(
                text = "Ngaji Subuh",
                color = AppColors.TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(text = "05:00 - 06:00 | 24 Mei 2026", color = AppColors.TextSecondary)
            Text(
                text = "MAHAD-PUTRA-01 - Terhubung",
                color = AppColors.AccentGreen,
                fontWeight = FontWeight.SemiBold,
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Hadir", "128", AppColors.AccentGreen, Modifier.weight(1f))
            AppStatCard("Belum Absen", "24", AppColors.WarningOrange, Modifier.weight(1f))
        }
        AppStatCard("Total Santri", "152", AppColors.Primary)

        AppInfoCard {
            Text(
                text = "Scan Terakhir",
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold,
            )
            Text(text = "Ahmad Fauzan - Berhasil", color = AppColors.AccentGreen)
            Text(text = "05:42:18", color = AppColors.TextSecondary)
        }

        AppPrimaryButton(text = "Daftar Hadir", onClick = {})
        AppPrimaryButton(text = "Belum Absen", onClick = {})
        AppPrimaryButton(text = "Absen Manual", onClick = {})
        OutlinedButton(
            border = BorderStroke(1.dp, AppColors.ErrorRed),
            onClick = {},
        ) {
            Text(text = "Tutup Sesi", color = AppColors.ErrorRed)
        }
    }
}
