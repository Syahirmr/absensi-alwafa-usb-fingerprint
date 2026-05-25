package com.alwafa.absensi.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alwafa.absensi.presentation.admin.AdminBackupRestoreScreen
import com.alwafa.absensi.presentation.admin.AdminDeviceManagementScreen
import com.alwafa.absensi.presentation.admin.AdminOperatorsScreen
import com.alwafa.absensi.presentation.admin.AdminSyncScreen
import com.alwafa.absensi.presentation.activity.ActivityListScreen
import com.alwafa.absensi.presentation.attendance.AttendanceOpenSessionScreen
import com.alwafa.absensi.presentation.attendance.AttendanceSessionScreen
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.dashboard.DashboardScreen
import com.alwafa.absensi.presentation.fingerprint.FingerprintEnrollScreen
import com.alwafa.absensi.presentation.fingerprint.FingerprintEnrollSuccessScreen
import com.alwafa.absensi.presentation.login.LoginRole
import com.alwafa.absensi.presentation.login.LoginScreen
import com.alwafa.absensi.presentation.operator.OperatorAbsentListScreen
import com.alwafa.absensi.presentation.operator.OperatorActivitySelectScreen
import com.alwafa.absensi.presentation.operator.OperatorDashboardScreen
import com.alwafa.absensi.presentation.operator.OperatorDeviceStatusScreen
import com.alwafa.absensi.presentation.operator.OperatorManualAttendanceScreen
import com.alwafa.absensi.presentation.operator.OperatorProfileScreen
import com.alwafa.absensi.presentation.operator.OperatorPresentListScreen
import com.alwafa.absensi.presentation.operator.OperatorSyncScreen
import com.alwafa.absensi.presentation.report.ReportScreen
import com.alwafa.absensi.presentation.settings.SettingsScreen
import com.alwafa.absensi.presentation.student.StudentDetailScreen
import com.alwafa.absensi.presentation.student.StudentListScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val onAdminBottomNavClick: (String) -> Unit = { route ->
        navController.navigate(route) {
            launchSingleTop = true
        }
    }
    val onOperatorBottomNavClick: (String) -> Unit = { route ->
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
                onLoginClick = { role ->
                    val destination = when (role) {
                        LoginRole.OPERATOR -> AppRoutes.OPERATOR_DASHBOARD
                        LoginRole.ADMIN -> AppRoutes.ADMIN_DASHBOARD
                    }
                    navController.navigate(destination) {
                        popUpTo(AppRoutes.LOGIN) {
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(AppRoutes.ADMIN_DASHBOARD) {
            DashboardScreen(
                onStudentsClick = { navController.navigate(AppRoutes.ADMIN_STUDENTS) },
                onActivitiesClick = { navController.navigate(AppRoutes.ADMIN_ACTIVITIES) },
                onOperatorsClick = { navController.navigate(AppRoutes.ADMIN_OPERATORS) },
                onReportsClick = { navController.navigate(AppRoutes.ADMIN_REPORTS) },
                onSyncClick = { navController.navigate(AppRoutes.ADMIN_SYNC) },
                onDeviceManagementClick = { navController.navigate(AppRoutes.ADMIN_DEVICE_MANAGEMENT) },
                onBackupRestoreClick = { navController.navigate(AppRoutes.ADMIN_BACKUP_RESTORE) },
                onSettingsClick = { navController.navigate(AppRoutes.ADMIN_SETTINGS) },
                onBottomNavClick = onAdminBottomNavClick,
            )
        }
        composable(AppRoutes.OPERATOR_DASHBOARD) {
            OperatorDashboardScreen(
                onDeviceStatusClick = { navController.navigate(AppRoutes.OPERATOR_DEVICE_STATUS) },
                onActivitySelectClick = { navController.navigate(AppRoutes.OPERATOR_ACTIVITY_SELECT) },
                onSessionClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_SESSION) },
                onReportClick = { navController.navigate(AppRoutes.OPERATOR_REPORT) },
                onSyncClick = { navController.navigate(AppRoutes.OPERATOR_SYNC) },
                onProfileClick = { navController.navigate(AppRoutes.OPERATOR_PROFILE) },
                onBottomNavClick = onOperatorBottomNavClick,
            )
        }
        composable(AppRoutes.ADMIN_STUDENTS) {
            StudentListScreen(
                onStudentClick = { navController.navigate(AppRoutes.ADMIN_STUDENT_DETAIL) },
                onBottomNavClick = onAdminBottomNavClick,
                bottomNavMode = AppBottomNavMode.ADMIN,
            )
        }
        composable(AppRoutes.ADMIN_STUDENT_DETAIL) {
            StudentDetailScreen(
                onEnrollFingerprintClick = { navController.navigate(AppRoutes.ADMIN_FINGERPRINT_ENROLL) },
                onBottomNavClick = onAdminBottomNavClick,
            )
        }
        composable(AppRoutes.ADMIN_FINGERPRINT_ENROLL) {
            FingerprintEnrollScreen(
                onCancelClick = { navController.popBackStack() },
                onSimulationDoneClick = { navController.navigate(AppRoutes.ADMIN_FINGERPRINT_ENROLL_SUCCESS) },
                onBottomNavClick = onAdminBottomNavClick,
            )
        }
        composable(AppRoutes.ADMIN_FINGERPRINT_ENROLL_SUCCESS) {
            FingerprintEnrollSuccessScreen(
                onEnrollAnotherClick = { navController.navigate(AppRoutes.ADMIN_FINGERPRINT_ENROLL) },
                onBackToDetailClick = {
                    navController.navigate(AppRoutes.ADMIN_STUDENT_DETAIL) {
                        popUpTo(AppRoutes.ADMIN_STUDENT_DETAIL) {
                            inclusive = true
                        }
                    }
                },
                onBottomNavClick = onAdminBottomNavClick,
            )
        }
        composable(AppRoutes.ADMIN_ACTIVITIES) {
            ActivityListScreen(onBottomNavClick = onAdminBottomNavClick)
        }
        composable(AppRoutes.ADMIN_OPERATORS) {
            AdminOperatorsScreen(onBottomNavClick = onAdminBottomNavClick)
        }
        composable(AppRoutes.ADMIN_REPORTS) {
            ReportScreen(
                onBottomNavClick = onAdminBottomNavClick,
                bottomNavMode = AppBottomNavMode.ADMIN,
            )
        }
        composable(AppRoutes.ADMIN_SYNC) {
            AdminSyncScreen(onBottomNavClick = onAdminBottomNavClick)
        }
        composable(AppRoutes.ADMIN_DEVICE_MANAGEMENT) {
            AdminDeviceManagementScreen(onBottomNavClick = onAdminBottomNavClick)
        }
        composable(AppRoutes.ADMIN_BACKUP_RESTORE) {
            AdminBackupRestoreScreen(onBottomNavClick = onAdminBottomNavClick)
        }
        composable(AppRoutes.ADMIN_SETTINGS) {
            SettingsScreen(
                onBottomNavClick = onAdminBottomNavClick,
                profileName = "Admin Ma'had Alwafa",
                profileRole = "Administrator Sistem",
                onOperatorsClick = { navController.navigate(AppRoutes.ADMIN_OPERATORS) },
                onDeviceManagementClick = { navController.navigate(AppRoutes.ADMIN_DEVICE_MANAGEMENT) },
                onBackupRestoreClick = { navController.navigate(AppRoutes.ADMIN_BACKUP_RESTORE) },
                onSyncClick = { navController.navigate(AppRoutes.ADMIN_SYNC) },
            )
        }
        composable(AppRoutes.OPERATOR_DEVICE_STATUS) {
            OperatorDeviceStatusScreen(
                onContinueClick = { navController.navigate(AppRoutes.OPERATOR_ACTIVITY_SELECT) },
                onBottomNavClick = onOperatorBottomNavClick,
            )
        }
        composable(AppRoutes.OPERATOR_ACTIVITY_SELECT) {
            OperatorActivitySelectScreen(
                onOpenSessionClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_OPEN_SESSION) },
                onBottomNavClick = onOperatorBottomNavClick,
            )
        }
        composable(AppRoutes.OPERATOR_ATTENDANCE_OPEN_SESSION) {
            AttendanceOpenSessionScreen(
                onOpenSessionClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_SESSION) },
                onBottomNavClick = onOperatorBottomNavClick,
                bottomNavMode = AppBottomNavMode.OPERATOR,
            )
        }
        composable(AppRoutes.OPERATOR_ATTENDANCE_SESSION) {
            AttendanceSessionScreen(
                onPresentListClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_PRESENT_LIST) },
                onAbsentListClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_ABSENT_LIST) },
                onManualAttendanceClick = { navController.navigate(AppRoutes.OPERATOR_ATTENDANCE_MANUAL) },
                onCloseSessionClick = {
                    navController.navigate(AppRoutes.OPERATOR_DASHBOARD) {
                        popUpTo(AppRoutes.OPERATOR_DASHBOARD)
                        launchSingleTop = true
                    }
                },
                onBottomNavClick = onOperatorBottomNavClick,
                bottomNavMode = AppBottomNavMode.OPERATOR,
            )
        }
        composable(AppRoutes.OPERATOR_ATTENDANCE_PRESENT_LIST) {
            OperatorPresentListScreen(onBottomNavClick = onOperatorBottomNavClick)
        }
        composable(AppRoutes.OPERATOR_ATTENDANCE_ABSENT_LIST) {
            OperatorAbsentListScreen(onBottomNavClick = onOperatorBottomNavClick)
        }
        composable(AppRoutes.OPERATOR_ATTENDANCE_MANUAL) {
            OperatorManualAttendanceScreen(onBottomNavClick = onOperatorBottomNavClick)
        }
        composable(AppRoutes.OPERATOR_REPORT) {
            ReportScreen(
                onBottomNavClick = onOperatorBottomNavClick,
                bottomNavMode = AppBottomNavMode.OPERATOR,
            )
        }
        composable(AppRoutes.OPERATOR_SYNC) {
            OperatorSyncScreen(onBottomNavClick = onOperatorBottomNavClick)
        }
        composable(AppRoutes.OPERATOR_PROFILE) {
            OperatorProfileScreen(
                onSyncClick = { navController.navigate(AppRoutes.OPERATOR_SYNC) },
                onBottomNavClick = onOperatorBottomNavClick,
            )
        }
    }
}
