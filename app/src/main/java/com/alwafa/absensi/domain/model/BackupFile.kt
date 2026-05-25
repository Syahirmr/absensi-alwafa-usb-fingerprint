package com.alwafa.absensi.domain.model

data class BackupFile(
    val id: String,
    val createdBy: String,
    val fileName: String,
    val filePath: String,
    val backupType: String,
    val checksum: String,
    val createdAt: String,
)
