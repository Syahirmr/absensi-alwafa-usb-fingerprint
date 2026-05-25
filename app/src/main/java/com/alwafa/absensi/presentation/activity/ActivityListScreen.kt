package com.alwafa.absensi.presentation.activity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun ActivityListScreen(onBottomNavClick: (String) -> Unit) {
    val activities = listOf(
        "Ngaji Subuh" to "Harian - 05:00",
        "Ngaji Maghrib" to "Harian - 18:00",
        "Senam Mingguan" to "Mingguan - Ahad",
        "Kerja Bakti" to "Event - Sabtu",
        "Kajian Akbar" to "Event - Jumat malam",
    )

    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_ACTIVITIES,
        onBottomNavClick = onBottomNavClick,
    ) {
        Row(horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Daftar Kegiatan",
                    color = AppColors.TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(text = "Jadwal kegiatan absensi santri", color = AppColors.TextSecondary)
            }
            Button(
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Primary),
                onClick = {},
            ) {
                Text(text = "Tambah Kegiatan")
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Semua", "Harian", "Mingguan", "Event").forEach { label ->
                AssistChip(onClick = {}, label = { Text(text = label) })
            }
        }

        activities.forEach { (name, description) ->
            AppInfoCard {
                Text(
                    text = name,
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(text = description, color = AppColors.TextSecondary)
            }
        }
    }
}
