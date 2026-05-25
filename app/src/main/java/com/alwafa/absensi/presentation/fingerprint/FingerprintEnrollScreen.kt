package com.alwafa.absensi.presentation.fingerprint

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun FingerprintEnrollScreen(
    onCancelClick: () -> Unit,
    onSimulationDoneClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_STUDENTS,
        onBottomNavClick = onBottomNavClick,
    ) {
        Text(text = "Enroll Fingerprint", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Pilih Jari", "Scan", "Selesai").forEach { label ->
                AssistChip(onClick = {}, label = { Text(text = label) })
            }
        }

        AppInfoCard {
            Text(text = "Ahmad Fauzan - Telunjuk Kanan", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text(text = "Letakkan jari pada area scan dummy", color = AppColors.TextSecondary)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(24.dp)
                    .clip(CircleShape)
                    .border(BorderStroke(3.dp, AppColors.Primary), CircleShape)
                    .clickable(onClick = onSimulationDoneClick),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "Fingerprint\nScan ke-2 dari 3", color = AppColors.Primary, fontWeight = FontWeight.Bold)
            }
            AppPrimaryButton(text = "Selesai Simulasi", onClick = onSimulationDoneClick)
            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                onClick = onCancelClick,
            ) {
                Text(text = "Batal")
            }
        }
    }
}
