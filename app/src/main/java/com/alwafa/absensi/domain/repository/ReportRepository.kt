package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.AttendanceSummary

interface ReportRepository {
    fun getAttendanceSummary(sessionId: String): AttendanceSummary
}
