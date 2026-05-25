package com.alwafa.absensi.presentation.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

private data class BottomNavItem(
    val route: String,
    val label: String,
    val marker: String,
)

enum class AppBottomNavMode {
    ADMIN,
    OPERATOR,
}

private val adminBottomNavItems = listOf(
    BottomNavItem(AppRoutes.ADMIN_DASHBOARD, "Dashboard", "D"),
    BottomNavItem(AppRoutes.ADMIN_STUDENTS, "Santri", "S"),
    BottomNavItem(AppRoutes.ADMIN_ATTENDANCE_OPEN_SESSION, "Absensi", "A"),
    BottomNavItem(AppRoutes.ADMIN_REPORT, "Laporan", "L"),
    BottomNavItem(AppRoutes.ADMIN_SETTINGS, "Pengaturan", "P"),
)

private val operatorBottomNavItems = listOf(
    BottomNavItem(AppRoutes.OPERATOR_DASHBOARD, "Beranda", "B"),
    BottomNavItem(AppRoutes.OPERATOR_ATTENDANCE_OPEN_SESSION, "Absensi", "A"),
    BottomNavItem(AppRoutes.OPERATOR_ATTENDANCE_LIST, "Daftar", "D"),
    BottomNavItem(AppRoutes.OPERATOR_REPORT, "Laporan", "L"),
    BottomNavItem(AppRoutes.OPERATOR_PROFILE, "Profil", "P"),
)

@Composable
fun AppBottomNavigationBar(
    selectedRoute: String,
    onNavigate: (String) -> Unit,
    mode: AppBottomNavMode = AppBottomNavMode.ADMIN,
) {
    val bottomNavItems = when (mode) {
        AppBottomNavMode.ADMIN -> adminBottomNavItems
        AppBottomNavMode.OPERATOR -> operatorBottomNavItems
    }

    NavigationBar(containerColor = AppColors.Card) {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                selected = selectedRoute == item.route,
                onClick = { onNavigate(item.route) },
                icon = {
                    Text(
                        text = item.marker,
                        fontWeight = FontWeight.Bold,
                    )
                },
                label = { Text(text = item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AppColors.Primary,
                    selectedTextColor = AppColors.Primary,
                    indicatorColor = AppColors.Background,
                    unselectedIconColor = AppColors.TextSecondary,
                    unselectedTextColor = AppColors.TextSecondary,
                ),
            )
        }
    }
}
