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
fun OperatorAttendanceListScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_ATTENDANCE_SESSION,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(
            text = "Daftar Absensi",
            color = AppColors.TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
        listOf(
            "Ahmad Fauzan - Hadir - 05:12",
            "Muhammad Fikri - Hadir - 05:18",
            "Rizky Maulana - Belum Absen",
            "Hasan Abdullah - Absen Manual",
        ).forEach { item ->
            AppInfoCard {
                Text(text = item, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
