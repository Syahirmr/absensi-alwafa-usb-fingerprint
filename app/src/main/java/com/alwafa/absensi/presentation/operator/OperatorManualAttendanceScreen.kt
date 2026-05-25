package com.alwafa.absensi.presentation.operator

import androidx.compose.material3.AssistChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppPrimaryButton
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun OperatorManualAttendanceScreen(onBottomNavClick: (String) -> Unit) {
    AppScreenScaffold(
        selectedRoute = AppRoutes.OPERATOR_ATTENDANCE_SESSION,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = AppBottomNavMode.OPERATOR,
    ) {
        Text(text = "Absen Manual", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        AppInfoCard {
            Text(text = "Khusus Admin/Operator berizin", color = AppColors.WarningOrange, fontWeight = FontWeight.Bold)
            AssistChip(onClick = {}, label = { Text(text = "Pilih Santri: Rizky Maulana") })
            AssistChip(onClick = {}, label = { Text(text = "Alasan: Fingerprint gagal") })
            AppPrimaryButton(text = "Simpan Dummy", onClick = {})
        }
    }
}
