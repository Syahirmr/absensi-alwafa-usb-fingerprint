package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.AuditLog

interface AuditRepository {
    fun recordAuditLog(auditLog: AuditLog): AuditLog
    fun getAuditLogs(): List<AuditLog>
}
