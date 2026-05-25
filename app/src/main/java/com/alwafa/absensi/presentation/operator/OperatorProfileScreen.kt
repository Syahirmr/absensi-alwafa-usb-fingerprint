package com.alwafa.absensi.presentation.operator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.clickable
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
fun OperatorProfileScreen(
    onSyncClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_PROFILE,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(
            text = "Profil Saya",
            color = AppColors.TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )
        AppInfoCard {
            Text(
                text = "Operator Ma'had Alwafa",
                color = AppColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(text = "Operator Absensi Putra", color = AppColors.TextSecondary)
            Text(text = "MAHAD-PUTRA-01 - Terhubung", color = AppColors.AccentGreen)
        }
        listOf(
            "Ubah PIN / Password",
            "Perangkat Terhubung",
            "Sync Data",
            "Tentang Aplikasi",
            "Keluar",
        ).forEach { menu ->
            AppInfoCard(
                modifier = Modifier.clickable {
                    if (menu == "Sync Data") {
                        onSyncClick()
                    }
                },
            ) {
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
