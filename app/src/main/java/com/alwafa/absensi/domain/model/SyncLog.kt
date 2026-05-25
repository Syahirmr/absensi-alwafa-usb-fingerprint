package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.SyncStatus

data class SyncLog(
    val id: String,
    val attendanceId: String,
    val syncType: String,
    val syncStatus: SyncStatus,
    val errorMessage: String?,
    val syncedAt: String?,
)
