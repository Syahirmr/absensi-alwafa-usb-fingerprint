package com.alwafa.absensi.data.fake

import com.alwafa.absensi.domain.model.AttendanceLog
import com.alwafa.absensi.domain.model.AttendanceSession
import com.alwafa.absensi.domain.model.AttendanceSummary
import com.alwafa.absensi.domain.model.ManualAttendanceReason
import com.alwafa.absensi.domain.model.SyncLog
import com.alwafa.absensi.domain.model.type.AttendanceMethod
import com.alwafa.absensi.domain.model.type.AttendanceSessionStatus
import com.alwafa.absensi.domain.model.type.AttendanceStatus
import com.alwafa.absensi.domain.model.type.SyncStatus

object FakeAttendance {
    const val SUBUH_SESSION_ID = "session-001"

    val activeSession = AttendanceSession(
        id = SUBUH_SESSION_ID,
        activityId = FakeActivities.NGAJI_SUBUH_ID,
        deviceId = FakeDevices.PUTRA_DEVICE_ID,
        openedBy = FakeUsers.OPERATOR_ID,
        sessionDate = "2026-05-25",
        openedAt = "2026-05-25T04:55:00",
        closedAt = null,
        status = AttendanceSessionStatus.OPEN,
        note = "Sesi dummy Ngaji Subuh",
    )

    val attendanceLogs = listOf(
        AttendanceLog("att-001", SUBUH_SESSION_ID, FakeStudents.AHMAD_ID, FakeDevices.PUTRA_DEVICE_ID, FakeUsers.OPERATOR_ID, "2026-05-25T05:12:00", AttendanceStatus.PRESENT, AttendanceMethod.FINGERPRINT, SyncStatus.PENDING, "hash-att-001"),
        AttendanceLog("att-002", SUBUH_SESSION_ID, FakeStudents.FIKRI_ID, FakeDevices.PUTRA_DEVICE_ID, FakeUsers.OPERATOR_ID, "2026-05-25T05:18:00", AttendanceStatus.PRESENT, AttendanceMethod.FINGERPRINT, SyncStatus.PENDING, "hash-att-002"),
        AttendanceLog("att-003", SUBUH_SESSION_ID, FakeStudents.RIZKY_ID, FakeDevices.PUTRA_DEVICE_ID, FakeUsers.OPERATOR_ID, "2026-05-25T05:25:00", AttendanceStatus.MANUAL, AttendanceMethod.MANUAL, SyncStatus.PENDING, "hash-att-003"),
        AttendanceLog("att-004", SUBUH_SESSION_ID, FakeStudents.AHMAD_ID, FakeDevices.PUTRA_DEVICE_ID, FakeUsers.OPERATOR_ID, "2026-05-25T05:30:00", AttendanceStatus.DUPLICATE_REJECTED, AttendanceMethod.FINGERPRINT, SyncStatus.FAILED, "hash-att-004"),
    )

    val summary = AttendanceSummary(
        totalParticipants = 5,
        totalPresent = 3,
        totalAbsent = 2,
        totalFailedScan = 1,
        totalManual = 1,
    )

    val manualReasons = listOf(
        ManualAttendanceReason(
            id = "manual-001",
            attendanceId = "att-003",
            reasonText = "Fingerprint gagal terbaca setelah beberapa percobaan",
            approvedBy = FakeUsers.ADMIN_ID,
            createdAt = "2026-05-25T05:26:00",
        ),
    )

    val syncLogs = listOf(
        SyncLog("sync-001", "att-001", "attendance_upload", SyncStatus.PENDING, null, null),
        SyncLog("sync-002", "att-004", "attendance_upload", SyncStatus.FAILED, "Koneksi belum tersedia", null),
    )
}
