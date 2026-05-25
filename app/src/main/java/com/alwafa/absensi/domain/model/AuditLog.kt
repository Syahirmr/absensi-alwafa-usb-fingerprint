package com.alwafa.absensi.domain.model

data class AuditLog(
    val id: String,
    val userId: String,
    val action: String,
    val entityName: String,
    val entityId: String,
    val description: String,
    val createdAt: String,
)
