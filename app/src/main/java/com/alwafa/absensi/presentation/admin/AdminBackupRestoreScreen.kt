package com.alwafa.absensi.presentation.admin

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun AdminBackupRestoreScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_SETTINGS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Backup & Restore", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "Mode offline-first", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Backup terakhir: 24 Mei 2026, 21:00", color = AppColors.TextSecondary)
            Text(text = "Restore terakhir: Belum pernah", color = AppColors.TextSecondary)
        }
        AppPrimaryButton(text = "Backup Data Dummy", onClick = {})
        AppPrimaryButton(text = "Restore Data Dummy", onClick = {})
    }
}
