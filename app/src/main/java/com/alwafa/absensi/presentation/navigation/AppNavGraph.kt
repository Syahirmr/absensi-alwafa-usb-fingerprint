package com.alwafa.absensi.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alwafa.absensi.presentation.activity.ActivityListScreen
import com.alwafa.absensi.presentation.attendance.AttendanceSessionScreen
import com.alwafa.absensi.presentation.dashboard.DashboardScreen
import com.alwafa.absensi.presentation.login.LoginScreen
import com.alwafa.absensi.presentation.report.ReportScreen
import com.alwafa.absensi.presentation.settings.SettingsScreen
import com.alwafa.absensi.presentation.student.StudentListScreen
import com.alwafa.absensi.presentation.sync.SyncScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val onBottomNavClick: (String) -> Unit = { route ->
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppRoutes.LOGIN,
    ) {
        composable(AppRoutes.LOGIN) {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(AppRoutes.DASHBOARD) {
                        popUpTo(AppRoutes.LOGIN) {
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(AppRoutes.DASHBOARD) {
            DashboardScreen(
                onStudentsClick = { navController.navigate(AppRoutes.STUDENTS) },
                onActivitiesClick = { navController.navigate(AppRoutes.ACTIVITIES) },
                onAttendanceClick = { navController.navigate(AppRoutes.ATTENDANCE_SESSION) },
                onReportsClick = { navController.navigate(AppRoutes.REPORTS) },
                onSyncClick = { navController.navigate(AppRoutes.SYNC) },
                onSettingsClick = { navController.navigate(AppRoutes.SETTINGS) },
                onBottomNavClick = onBottomNavClick,
            )
        }
        composable(AppRoutes.STUDENTS) {
            StudentListScreen(onBottomNavClick = onBottomNavClick)
        }
        composable(AppRoutes.ACTIVITIES) {
            ActivityListScreen(onBottomNavClick = onBottomNavClick)
        }
        composable(AppRoutes.ATTENDANCE_SESSION) {
            AttendanceSessionScreen(onBottomNavClick = onBottomNavClick)
        }
        composable(AppRoutes.REPORTS) {
            ReportScreen(onBottomNavClick = onBottomNavClick)
        }
        composable(AppRoutes.SYNC) {
            SyncScreen()
        }
        composable(AppRoutes.SETTINGS) {
            SettingsScreen(onBottomNavClick = onBottomNavClick)
        }
    }
}
