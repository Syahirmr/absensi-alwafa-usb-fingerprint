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
fun AdminSyncScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_SETTINGS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Sync Data", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "Status Sinkronisasi", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Mode: Offline-first", color = AppColors.TextSecondary)
            Text(text = "Antrian upload: 12 log absensi", color = AppColors.TextSecondary)
            Text(text = "Last sync: Hari ini, 04:45", color = AppColors.TextSecondary)
        }
        AppPrimaryButton(text = "Sync Dummy", onClick = {})
    }
}
