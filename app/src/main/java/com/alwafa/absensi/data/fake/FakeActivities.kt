package com.alwafa.absensi.data.fake

import com.alwafa.absensi.domain.model.Activity
import com.alwafa.absensi.domain.model.ActivityParticipantScope
import com.alwafa.absensi.domain.model.type.ActivityType
import com.alwafa.absensi.domain.model.type.ClassLevel
import com.alwafa.absensi.domain.model.type.DataStatus
import com.alwafa.absensi.domain.model.type.Gender

object FakeActivities {
    const val NGAJI_SUBUH_ID = "activity-001"
    const val NGAJI_MAGHRIB_ID = "activity-002"
    const val SENAM_MINGGUAN_ID = "activity-003"
    const val KERJA_BAKTI_ID = "activity-004"
    const val KAJIAN_AKBAR_ID = "activity-005"

    val activities = listOf(
        Activity(NGAJI_SUBUH_ID, "Ngaji Subuh", ActivityType.DAILY, null, null, "05:00", "06:00", DataStatus.ACTIVE),
        Activity(NGAJI_MAGHRIB_ID, "Ngaji Maghrib", ActivityType.DAILY, null, null, "18:00", "19:00", DataStatus.ACTIVE),
        Activity(SENAM_MINGGUAN_ID, "Senam Mingguan", ActivityType.WEEKLY, "Ahad", null, "06:30", "07:15", DataStatus.ACTIVE),
        Activity(KERJA_BAKTI_ID, "Kerja Bakti", ActivityType.EVENT, null, "2026-05-30", "07:00", "08:30", DataStatus.ACTIVE),
        Activity(KAJIAN_AKBAR_ID, "Kajian Akbar", ActivityType.EVENT, null, "2026-06-01", "20:00", "21:30", DataStatus.ACTIVE),
    )

    val participantScopes = listOf(
        ActivityParticipantScope("scope-001", NGAJI_SUBUH_ID, Gender.PUTRA, null, "Semua santri putra"),
        ActivityParticipantScope("scope-002", NGAJI_MAGHRIB_ID, Gender.PUTRA, null, "Semua santri putra"),
        ActivityParticipantScope("scope-003", SENAM_MINGGUAN_ID, null, null, "Semua santri"),
        ActivityParticipantScope("scope-004", KERJA_BAKTI_ID, null, ClassLevel.CLASS_2, "Santri kelas 2"),
        ActivityParticipantScope("scope-005", KAJIAN_AKBAR_ID, null, null, "Semua santri"),
    )
}
