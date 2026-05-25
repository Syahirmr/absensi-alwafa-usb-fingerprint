package com.alwafa.absensi

import androidx.compose.runtime.Composable
import com.alwafa.absensi.presentation.navigation.AppNavGraph
import com.alwafa.absensi.ui.theme.AbsensiAlwafaTheme

@Composable
fun AbsensiAlwafaApp() {
    AbsensiAlwafaTheme {
        AppNavGraph()
    }
}
