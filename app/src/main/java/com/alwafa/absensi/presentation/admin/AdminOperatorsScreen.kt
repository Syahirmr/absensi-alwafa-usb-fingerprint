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
fun AdminOperatorsScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_SETTINGS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Kelola Operator", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        listOf("Ustadz Ahmad - Operator Putra", "Ustadz Fikri - Operator Putri", "Keamanan Pagi - Operator Umum").forEach {
            AppInfoCard {
                Text(text = it, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
                Text(text = "Status: Aktif | Hak akses: Absensi", color = AppColors.TextSecondary)
            }
        }
    }
}
