package com.alwafa.absensi.domain.model

data class AttendanceSummary(
    val totalParticipants: Int,
    val totalPresent: Int,
    val totalAbsent: Int,
    val totalFailedScan: Int,
    val totalManual: Int,
)
