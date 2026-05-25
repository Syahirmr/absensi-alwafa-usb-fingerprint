package com.alwafa.absensi.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun SettingsScreen(
    onBottomNavClick: (String) -> Unit,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
    profileName: String = "Admin Ma'had Alwafa",
    profileRole: String = "Operator Absensi Putra",
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_SETTINGS,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.ADMIN,
    ) {
        Text(
            text = "Profil Saya",
            color = AppColors.TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        AppInfoCard {
            Text(
                text = profileName,
                color = AppColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(text = profileRole, color = AppColors.TextSecondary)
            Text(text = "MAHAD-PUTRA-01", color = AppColors.AccentGreen)
        }

        listOf(
            "Ubah Password",
            "Pengaturan Akun",
            "Perangkat Saya",
            "Backup & Restore",
            "Tentang Aplikasi",
            "Backup Data",
            "Restore Data",
            "Validasi Device",
            "Keluar",
        ).forEach { menu ->
            AppInfoCard {
                Row(horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        modifier = Modifier.weight(1f),
                        text = menu,
                        color = if (menu == "Keluar") AppColors.ErrorRed else AppColors.TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(text = ">", color = AppColors.TextSecondary)
                }
            }
        }
    }
}
