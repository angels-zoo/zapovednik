package ru.sangel.zaya.data.device.api

class StubDeviceSource: DeviceSource {
    override suspend fun addDevice(macAddress: String) {

    }

    override suspend fun deleteDevice(macAddress: String) {
    }

    override suspend fun createNewEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    ) {
    }

    override suspend fun stopEvent() {
    }

    override suspend fun getEvent() {
    }
}