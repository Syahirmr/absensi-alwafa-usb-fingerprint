package com.alwafa.absensi.presentation.report

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AssistChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.components.AppStatCard
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun ReportScreen(
    onBottomNavClick: (String) -> Unit,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
) {
    val selectedRoute = when (bottomNavMode) {
        AppBottomNavMode.ADMIN -> AppRoutes.ADMIN_REPORTS
        AppBottomNavMode.OPERATOR -> AppRoutes.OPERATOR_REPORT
    }

    AppScreenScaffold(
        selectedRoute = selectedRoute,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = bottomNavMode,
    ) {
        Text(
            text = "Laporan Absensi",
            color = AppColors.TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
        )

        AppInfoCard {
            Text(
                text = "Filter Laporan",
                color = AppColors.TextPrimary,
                fontWeight = FontWeight.Bold,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Kegiatan", "Kelas", "Jenis Kelamin").forEach { label ->
                    AssistChip(onClick = {}, label = { Text(text = label) })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text(text = "Tanggal Mulai") })
                AssistChip(onClick = {}, label = { Text(text = "Tanggal Selesai") })
            }
            AppPrimaryButton(
                text = "Tampilkan Laporan",
                onClick = {},
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AppStatCard("Total Hadir", "412", AppColors.AccentGreen, Modifier.weight(1f))
            AppStatCard("Manual", "8", AppColors.WarningOrange, Modifier.weight(1f))
        }
        AppStatCard("Belum Hadir", "37", AppColors.ErrorRed)

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = {},
            ) {
                Text(text = "Export CSV")
            }
            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = {},
            ) {
                Text(text = "Export Excel")
            }
        }
        OutlinedButton(onClick = {}) {
            Text(text = "Export PDF")
        }
    }
}
