package com.alwafa.absensi.data.fake

import com.alwafa.absensi.domain.model.User
import com.alwafa.absensi.domain.model.type.DataStatus
import com.alwafa.absensi.domain.model.type.UserRole

object FakeUsers {
    const val ADMIN_ID = "user-admin-001"
    const val OPERATOR_ID = "user-operator-001"

    val users = listOf(
        User(
            id = ADMIN_ID,
            name = "Admin Ma'had Alwafa",
            role = UserRole.ADMIN,
            status = DataStatus.ACTIVE,
            lastLogin = "2026-05-24T21:00:00",
        ),
        User(
            id = OPERATOR_ID,
            name = "Operator Keamanan",
            role = UserRole.OPERATOR,
            status = DataStatus.ACTIVE,
            lastLogin = "2026-05-25T04:45:00",
        ),
    )
}
