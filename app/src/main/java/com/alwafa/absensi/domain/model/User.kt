package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.DataStatus
import com.alwafa.absensi.domain.model.type.UserRole

data class User(
    val id: String,
    val name: String,
    val role: UserRole,
    val status: DataStatus,
    val lastLogin: String?,
)
