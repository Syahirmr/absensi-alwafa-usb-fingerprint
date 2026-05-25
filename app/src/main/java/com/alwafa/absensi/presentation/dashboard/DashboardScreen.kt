package com.alwafa.absensi.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    onStudentsClick: () -> Unit,
    onActivitiesClick: () -> Unit,
    onAttendanceClick: () -> Unit,
    onReportsClick: () -> Unit,
    onSyncClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = "Dashboard")
        DashboardButton(text = "Data Santri", onClick = onStudentsClick)
        DashboardButton(text = "Kegiatan", onClick = onActivitiesClick)
        DashboardButton(text = "Sesi Absensi", onClick = onAttendanceClick)
        DashboardButton(text = "Laporan", onClick = onReportsClick)
        DashboardButton(text = "Sinkronisasi", onClick = onSyncClick)
        DashboardButton(text = "Pengaturan", onClick = onSettingsClick)
    }
}

@Composable
private fun DashboardButton(
    text: String,
    onClick: () -> Unit,
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Text(text = text)
    }
}
