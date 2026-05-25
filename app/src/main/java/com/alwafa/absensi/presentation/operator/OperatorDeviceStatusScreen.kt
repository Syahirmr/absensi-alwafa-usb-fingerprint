package com.alwafa.absensi.presentation.operator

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
fun OperatorDeviceStatusScreen(
    onContinueClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_ACTIVITY_SELECT,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(text = "Validasi USB Device", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "MAHAD-PUTRA-01", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Device ID: USB-FP-001", color = AppColors.TextSecondary)
            Text(text = "Scope: Putra", color = AppColors.TextSecondary)
            Text(text = "Status koneksi: Terhubung", color = AppColors.AccentGreen)
            Text(text = "Storage: 68% tersedia", color = AppColors.TextSecondary)
            Text(text = "Last sync: Hari ini, 04:45", color = AppColors.TextSecondary)
        }
        AppPrimaryButton(text = "Lanjut Pilih Kegiatan", onClick = onContinueClick)
    }
}
