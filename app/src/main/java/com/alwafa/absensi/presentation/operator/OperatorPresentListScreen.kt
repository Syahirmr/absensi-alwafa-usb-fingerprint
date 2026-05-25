package com.alwafa.absensi.presentation.operator

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun OperatorPresentListScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_ATTENDANCE_SESSION,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(text = "Daftar Hadir", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        listOf("Ahmad Fauzan - 05:12", "Muhammad Fikri - 05:18", "Farhan Zaki - 05:21").forEach {
            AppInfoCard { Text(text = it, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold) }
        }
    }
}
