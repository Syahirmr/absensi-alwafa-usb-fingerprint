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

private val bottomNavItems = listOf(
    BottomNavItem(AppRoutes.DASHBOARD, "Dashboard", "D"),
    BottomNavItem(AppRoutes.STUDENTS, "Santri", "S"),
    BottomNavItem(AppRoutes.ATTENDANCE_SESSION, "Absensi", "A"),
    BottomNavItem(AppRoutes.REPORTS, "Laporan", "L"),
    BottomNavItem(AppRoutes.SETTINGS, "Pengaturan", "P"),
)

@Composable
fun AppBottomNavigationBar(
    selectedRoute: String,
    onNavigate: (String) -> Unit,
) {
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
