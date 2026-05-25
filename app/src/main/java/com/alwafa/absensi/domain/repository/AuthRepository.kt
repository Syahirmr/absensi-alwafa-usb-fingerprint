package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.User
import com.alwafa.absensi.domain.model.type.UserRole

interface AuthRepository {
    fun login(identifier: String, password: String, role: UserRole): User?
    fun logout()
    fun getCurrentUser(): User?
}
