package com.alwafa.absensi.domain.model

data class ManualAttendanceReason(
    val id: String,
    val attendanceId: String,
    val reasonText: String,
    val approvedBy: String,
    val createdAt: String,
)
