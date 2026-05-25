package com.alwafa.absensi.presentation.admin

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun AdminDeviceManagementScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_SETTINGS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Manajemen Device", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "MAHAD-PUTRA-01", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Device ID: USB-FP-001", color = AppColors.TextSecondary)
            Text(text = "Scope: Putra", color = AppColors.TextSecondary)
            Text(text = "Status: Terdaftar dan valid", color = AppColors.AccentGreen)
        }
        AppInfoCard {
            Text(text = "Aksi Admin Dummy", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Validasi Device", color = AppColors.TextSecondary)
            Text(text = "Reset Perangkat", color = AppColors.ErrorRed)
            Text(text = "Konfigurasi keamanan device", color = AppColors.TextSecondary)
        }
    }
}
