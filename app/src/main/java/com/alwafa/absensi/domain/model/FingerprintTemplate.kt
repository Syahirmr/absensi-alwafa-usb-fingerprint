package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.DataStatus

data class FingerprintTemplate(
    val id: String,
    val studentId: String,
    val deviceId: String,
    val templateId: String,
    val fingerLabel: String,
    val status: DataStatus,
    val enrolledAt: String,
)
