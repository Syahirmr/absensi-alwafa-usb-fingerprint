package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.BackupFile

interface BackupRepository {
    fun createBackup(createdBy: String): BackupFile
    fun restoreBackup(backupFile: BackupFile): Boolean
}
