package com.alwafa.absensi.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alwafa.absensi.presentation.theme.AppColors

@Composable
fun AppScreenScaffold(
    selectedRoute: String,
    onBottomNavClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    showBottomBar: Boolean = true,
    bottomNavMode: AppBottomNavMode = AppBottomNavMode.ADMIN,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppColors.Background,
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavigationBar(
                    selectedRoute = selectedRoute,
                    onNavigate = onBottomNavClick,
                    mode = bottomNavMode,
                )
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(contentPadding)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = content,
        )
    }
}
