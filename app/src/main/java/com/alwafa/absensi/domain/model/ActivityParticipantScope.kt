package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.ClassLevel
import com.alwafa.absensi.domain.model.type.Gender

data class ActivityParticipantScope(
    val id: String,
    val activityId: String,
    val genderScope: Gender?,
    val classScope: ClassLevel?,
    val description: String,
)
