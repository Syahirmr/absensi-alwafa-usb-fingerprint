package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.AttendanceSessionStatus

data class AttendanceSession(
    val id: String,
    val activityId: String,
    val deviceId: String,
    val openedBy: String,
    val sessionDate: String,
    val openedAt: String,
    val closedAt: String?,
    val status: AttendanceSessionStatus,
    val note: String?,
)
