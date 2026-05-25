package com.alwafa.absensi.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.components.AppStatCard
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun DashboardScreen(
    onStudentsClick: () -> Unit,
    onActivitiesClick: () -> Unit,
    onOperatorsClick: () -> Unit,
    onReportsClick: () -> Unit,
    onSyncClick: () -> Unit,
    onDeviceManagementClick: () -> Unit,
    onBackupRestoreClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_DASHBOARD,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.ADMIN,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.Primary, RoundedCornerShape(24.dp))
                .padding(20.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Ma'had Alwafa",
                    color = AppColors.Card,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "Assalamu'alaikum, Admin",
                    color = AppColors.Card.copy(alpha = 0.9f),
                )
                Text(
                    text = "Alwafa Attend",
                    color = AppColors.Card.copy(alpha = 0.78f),
                    fontSize = 13.sp,
                )
            }
        }

        AppInfoCard {
            Text(
                text = "Perangkat Terhubung",
                color = AppColors.AccentGreen,
                fontWeight = FontWeight.Bold,
            )
            Text(
                modifier = Modifier.padding(top = 8.dp),
                text = "MAHAD-PUTRA-01",
                color = AppColors.TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(text = "Scope: Putra", color = AppColors.TextSecondary)
            Text(text = "Battery: 84%", color = AppColors.TextSecondary)
            Text(text = "Storage: 68% tersedia", color = AppColors.TextSecondary)
            Text(text = "Last sync: Hari ini, 04:45", color = AppColors.TextSecondary)
        }

        Text(text = "Ringkasan Sistem", color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Santri Aktif", "152", AppColors.Primary, Modifier.weight(1f))
            AppStatCard("Fingerprint", "139", AppColors.AccentGreen, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Kegiatan", "12", AppColors.WarningOrange, Modifier.weight(1f))
            AppStatCard("Operator", "4", AppColors.ErrorRed, Modifier.weight(1f))
        }

        Text(
            text = "Menu Pengelolaan Admin",
            color = AppColors.TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )
        DashboardActivityCard("Kelola Santri", "Data dan enrollment fingerprint", "Buka", onStudentsClick)
        DashboardActivityCard("Kelola Kegiatan", "Ngaji Subuh, Ngaji Maghrib, Kerja Bakti", "Buka", onActivitiesClick)
        DashboardActivityCard("Enrollment Fingerprint", "Mulai dari Detail Santri", "Kelola", onStudentsClick)
        DashboardActivityCard("Kelola Operator", "Akun petugas dan hak akses", "Buka", onOperatorsClick)
        DashboardActivityCard("Laporan", "Rekap absensi dan export dummy", "Lihat", onReportsClick)
        DashboardActivityCard("Backup & Restore", "Cadangan data offline-first", "Buka", onBackupRestoreClick)
        DashboardActivityCard("Manajemen Device", "Konfigurasi dan validasi perangkat", "Buka", onDeviceManagementClick)
        DashboardActivityCard("Sync Data", "Sinkronisasi dummy", "Buka", onSyncClick)
        DashboardActivityCard("Pengaturan", "Akun dan konfigurasi aplikasi", "Buka", onSettingsClick)
    }
}

@Composable
private fun DashboardActivityCard(
    title: String,
    time: String,
    status: String,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.Card),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = AppColors.TextPrimary, fontWeight = FontWeight.SemiBold)
                Text(text = time, color = AppColors.TextSecondary)
            }
            Text(text = status, color = AppColors.Primary, fontWeight = FontWeight.SemiBold)
        }
    }
}
