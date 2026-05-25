package com.alwafa.absensi.data.fake

import com.alwafa.absensi.domain.model.Device
import com.alwafa.absensi.domain.model.type.DeviceScope
import com.alwafa.absensi.domain.model.type.DeviceStatus

object FakeDevices {
    const val PUTRA_DEVICE_ID = "device-putra-001"
    const val PUTRI_DEVICE_ID = "device-putri-001"

    val devices = listOf(
        Device(
            id = PUTRA_DEVICE_ID,
            name = "MAHAD-PUTRA-01",
            scope = DeviceScope.PUTRA,
            status = DeviceStatus.CONNECTED,
            apkVersion = "1.0.0",
            storageCapacity = "68% tersedia",
            lastSyncAt = "2026-05-25T04:45:00",
        ),
        Device(
            id = PUTRI_DEVICE_ID,
            name = "MAHAD-PUTRI-01",
            scope = DeviceScope.PUTRI,
            status = DeviceStatus.DISCONNECTED,
            apkVersion = "1.0.0",
            storageCapacity = "72% tersedia",
            lastSyncAt = "2026-05-24T20:15:00",
        ),
    )
}
