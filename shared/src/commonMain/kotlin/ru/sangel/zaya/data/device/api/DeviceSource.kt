package ru.sangel.zaya.data.device.api

interface DeviceSource {
    suspend fun addDevice(macAddress: String)

    suspend fun deleteDevice(macAddress: String)

    suspend fun createNewEvent(
        startLatitude: Float,
        startLongitude: Float,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    )

    suspend fun stopEvent()

    suspend fun getEvent()
}