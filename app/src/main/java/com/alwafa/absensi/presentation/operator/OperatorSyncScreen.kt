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
fun OperatorSyncScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_PROFILE,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(text = "Sync Data", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "Sinkronisasi Operator", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Data absensi tersimpan lokal terlebih dahulu.", color = AppColors.TextSecondary)
            Text(text = "Antrian sync: 6 log", color = AppColors.TextSecondary)
        }
        AppPrimaryButton(text = "Sync Dummy", onClick = {})
    }
}
