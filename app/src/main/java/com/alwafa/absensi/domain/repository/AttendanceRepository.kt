package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.AttendanceLog
import com.alwafa.absensi.domain.model.AttendanceSession
import com.alwafa.absensi.domain.model.Student

interface AttendanceRepository {
    fun openSession(session: AttendanceSession): AttendanceSession
    fun closeSession(sessionId: String): AttendanceSession?
    fun getActiveSession(): AttendanceSession?
    fun recordAttendance(attendanceLog: AttendanceLog): AttendanceLog
    fun getPresentStudents(sessionId: String): List<Student>
    fun getAbsentStudents(sessionId: String): List<Student>
    fun checkDuplicateAttendance(sessionId: String, studentId: String): Boolean
}
