package com.alwafa.absensi.presentation.operator

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun OperatorActivitySelectScreen(
    onOpenSessionClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_ACTIVITY_SELECT,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(text = "Pilih Kegiatan", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        listOf(
            "Ngaji Subuh" to "05:00 - 06:00 | Harian | Putra | Masjid",
            "Ngaji Maghrib" to "18:00 - 19:00 | Harian | Putra | Masjid",
            "Senam Mingguan" to "06:30 - 07:15 | Mingguan | Umum | Lapangan",
            "Kerja Bakti" to "07:00 - 08:30 | Event | Umum | Area Ma'had",
            "Kajian Akbar" to "20:00 - 21:30 | Event | Umum | Aula",
        ).forEach { (title, desc) ->
            AppInfoCard {
                Text(text = title, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Text(text = desc, color = AppColors.TextSecondary)
                AppPrimaryButton(modifier = Modifier, text = "Pilih Kegiatan", onClick = onOpenSessionClick)
            }
        }
    }
}
