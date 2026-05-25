package com.alwafa.absensi.domain.repository

interface SyncRepository {
    fun getPendingSyncCount(): Int
    fun syncPendingData(): Boolean
}
