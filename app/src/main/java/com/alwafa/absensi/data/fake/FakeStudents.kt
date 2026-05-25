package com.alwafa.absensi.data.fake

import com.alwafa.absensi.domain.model.FingerprintTemplate
import com.alwafa.absensi.domain.model.Student
import com.alwafa.absensi.domain.model.type.ClassLevel
import com.alwafa.absensi.domain.model.type.DataStatus
import com.alwafa.absensi.domain.model.type.Gender

object FakeStudents {
    const val AHMAD_ID = "student-001"
    const val FIKRI_ID = "student-002"
    const val RIZKY_ID = "student-003"
    const val AISYAH_ID = "student-004"
    const val FATIMAH_ID = "student-005"

    val students = listOf(
        Student(AHMAD_ID, "240701", "Ahmad Fauzan", ClassLevel.CLASS_1, Gender.PUTRA, DataStatus.ACTIVE, "Santri reguler", "2026-05-01T08:00:00"),
        Student(FIKRI_ID, "240702", "Muhammad Fikri", ClassLevel.CLASS_1, Gender.PUTRA, DataStatus.ACTIVE, "Fingerprint sebagian", "2026-05-01T08:10:00"),
        Student(RIZKY_ID, "240703", "Rizky Maulana", ClassLevel.CLASS_2, Gender.PUTRA, DataStatus.ACTIVE, "Belum enroll lengkap", "2026-05-01T08:20:00"),
        Student(AISYAH_ID, "240704", "Aisyah Zahra", ClassLevel.CLASS_1, Gender.PUTRI, DataStatus.ACTIVE, "Santri putri", "2026-05-01T08:30:00"),
        Student(FATIMAH_ID, "240705", "Fatimah Nur", ClassLevel.CLASS_2, Gender.PUTRI, DataStatus.ACTIVE, "Santri putri", "2026-05-01T08:40:00"),
    )

    val fingerprints = listOf(
        FingerprintTemplate("fp-001", AHMAD_ID, FakeDevices.PUTRA_DEVICE_ID, "TPL-240701-R1", "Telunjuk Kanan", DataStatus.ACTIVE, "2026-05-02T09:00:00"),
        FingerprintTemplate("fp-002", AHMAD_ID, FakeDevices.PUTRA_DEVICE_ID, "TPL-240701-L1", "Telunjuk Kiri", DataStatus.ACTIVE, "2026-05-02T09:05:00"),
        FingerprintTemplate("fp-003", FIKRI_ID, FakeDevices.PUTRA_DEVICE_ID, "TPL-240702-R1", "Telunjuk Kanan", DataStatus.ACTIVE, "2026-05-02T09:10:00"),
        FingerprintTemplate("fp-004", AISYAH_ID, FakeDevices.PUTRI_DEVICE_ID, "TPL-240704-R1", "Telunjuk Kanan", DataStatus.ACTIVE, "2026-05-02T10:00:00"),
    )
}
