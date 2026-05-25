package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.ClassLevel
import com.alwafa.absensi.domain.model.type.DataStatus
import com.alwafa.absensi.domain.model.type.Gender

data class Student(
    val id: String,
    val nis: String,
    val name: String,
    val classLevel: ClassLevel,
    val gender: Gender,
    val status: DataStatus,
    val note: String?,
    val registeredAt: String,
)
