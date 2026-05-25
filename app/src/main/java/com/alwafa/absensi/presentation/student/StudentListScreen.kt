package com.alwafa.absensi.presentation.student

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.clickable
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alwafa.absensi.presentation.components.AppBottomNavMode
import com.alwafa.absensi.presentation.components.AppInfoCard
import com.alwafa.absensi.presentation.components.AppScreenScaffold
import com.alwafa.absensi.presentation.navigation.AppRoutes
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun StudentListScreen(
    onStudentClick: () -> Unit,
    onBottomNavClick: (String) -> Unit,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
) {
    val students = listOf(
        "Ahmad Fauzan" to "Kelas 7A - Fingerprint 2/2",
        "Muhammad Fikri" to "Kelas 8B - Fingerprint 1/2",
        "Rizky Maulana" to "Kelas 9A - Fingerprint 2/2",
        "Hasan Abdullah" to "Kelas 7B - Fingerprint 0/2",
        "Farhan Zaki" to "Kelas 8A - Fingerprint 1/2",
    )

    AppScreenScaffold(
        selectedRoute = AppRoutes.ADMIN_STUDENTS,
        onBottomNavClick = onBottomNavClick,
        bottomNavMode = bottomNavMode,
    ) {
        Row(horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Kelola Santri",
                    color = AppColors.TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(text = "Data santri dan status fingerprint", color = AppColors.TextSecondary)
            }
            Button(
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Primary),
                onClick = {},
            ) {
                Text(text = "Tambah Santri")
            }
        }

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text(text = "Cari santri") },
            placeholder = { Text(text = "Nama atau kelas") },
            singleLine = true,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Semua", "Aktif", "Belum Enroll").forEach { label ->
                AssistChip(onClick = {}, label = { Text(text = label) })
            }
        }

        students.forEach { (name, description) ->
            AppInfoCard(
                modifier = Modifier.clickable(onClick = onStudentClick),
            ) {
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
