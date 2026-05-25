package com.alwafa.absensi.domain.model

import com.alwafa.absensi.domain.model.type.DeviceScope
import com.alwafa.absensi.domain.model.type.DeviceStatus

data class Device(
    val id: String,
    val name: String,
    val scope: DeviceScope,
    val status: DeviceStatus,
    val apkVersion: String,
    val storageCapacity: String,
    val lastSyncAt: String?,
)
