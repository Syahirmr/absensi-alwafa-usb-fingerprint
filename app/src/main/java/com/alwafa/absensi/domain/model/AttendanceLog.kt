package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.AttendanceMethod
import com.alwafa.absensi.domain.model.type.AttendanceStatus
import com.alwafa.absensi.domain.model.type.SyncStatus

data class AttendanceLog(
    val id: String,
    val sessionId: String,
    val studentId: String,
    val deviceId: String,
    val recordedBy: String,
    val scanTime: String,
    val status: AttendanceStatus,
    val method: AttendanceMethod,
    val syncStatus: SyncStatus,
    val hashLog: String,
)
