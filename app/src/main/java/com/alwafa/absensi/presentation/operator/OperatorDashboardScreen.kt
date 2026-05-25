package com.alwafa.absensi.presentation.operator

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
fun OperatorDashboardScreen(
    onDeviceStatusClick: () -> Unit,
    onActivitySelectClick: () -> Unit,
    onSessionClick: () -> Unit,
    onReportClick: () -> Unit,
    onSyncClick: () -> Unit,
    onProfileClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_DASHBOARD,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.Primary, RoundedCornerShape(24.dp))
                .padding(20.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Assalamu'alaikum, Operator",
                    color = AppColors.Card,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(text = "24 Mei 2026 | 04:55 WIB", color = AppColors.Card.copy(alpha = 0.88f))
                Text(text = "Beranda Operator", color = AppColors.Card.copy(alpha = 0.78f))
            }
        }

        AppInfoCard {
            Text(text = "Perangkat Terhubung", color = AppColors.AccentGreen, fontWeight = FontWeight.Bold)
            Text(text = "MAHAD-PUTRA-01", color = AppColors.TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Text(text = "Device ID: USB-FP-001", color = AppColors.TextSecondary)
            Text(text = "Scope: Putra", color = AppColors.TextSecondary)
            Text(text = "Status: Valid dan terhubung", color = AppColors.TextSecondary)
            Text(text = "Storage: 68% tersedia", color = AppColors.TextSecondary)
            Text(text = "Last sync: Hari ini, 04:45", color = AppColors.TextSecondary)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Kegiatan Berjalan", "1", AppColors.Primary, Modifier.weight(1f))
            AppStatCard("Total Hadir", "128", AppColors.AccentGreen, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Belum Hadir", "24", AppColors.WarningOrange, Modifier.weight(1f))
            AppStatCard("Gagal/Manual", "8", AppColors.ErrorRed, Modifier.weight(1f))
        }

        Text(text = "Kegiatan Hari Ini", color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OperatorActivityCard("Ngaji Subuh", "05:00 - 06:00", "Pilih", onActivitySelectClick)
        OperatorActivityCard("Ngaji Maghrib", "18:00 - 19:00", "Pilih", onActivitySelectClick)
        OperatorActivityCard("Senam Mingguan", "06:30 - 07:15", "Pilih", onActivitySelectClick)
        Text(text = "Aksi Utama", color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        OperatorActivityCard("Validasi Device", "Cek USB fingerprint sebelum absensi", "Buka", onDeviceStatusClick)
        OperatorActivityCard("Pilih/Buka Sesi Absensi", "Mulai absensi kegiatan", "Buka", onActivitySelectClick)
        OperatorActivityCard("Lihat Sesi Berjalan", "Monitoring scan saat ini", "Buka", onSessionClick)
        OperatorActivityCard("Laporan Hari Ini", "Ringkasan sementara", "Lihat", onReportClick)
        OperatorActivityCard("Sync Data", "Sinkronisasi dummy saat online", "Buka", onSyncClick)
        OperatorActivityCard("Profil Operator", "Pengaturan akun", "Buka", onProfileClick)
    }
}

@Composable
private fun OperatorActivityCard(
    title: String,
    subtitle: String,
    action: String,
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
                Text(text = subtitle, color = AppColors.TextSecondary)
            }
            Text(text = action, color = AppColors.Primary, fontWeight = FontWeight.SemiBold)
        }
    }
}
