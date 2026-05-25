package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.ActivityType
import com.alwafa.absensi.domain.model.type.DataStatus

data class Activity(
    val id: String,
    val name: String,
    val type: ActivityType,
    val dayOfWeek: String?,
    val eventDate: String?,
    val startTime: String,
    val endTime: String,
    val status: DataStatus,
)
