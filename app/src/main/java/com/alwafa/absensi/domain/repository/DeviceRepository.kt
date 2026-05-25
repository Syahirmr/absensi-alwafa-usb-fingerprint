package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.Device

interface DeviceRepository {
    fun getConnectedDevice(): Device?
    fun validateDevice(deviceId: String): Boolean
    fun getRegisteredDevices(): List<Device>
}
