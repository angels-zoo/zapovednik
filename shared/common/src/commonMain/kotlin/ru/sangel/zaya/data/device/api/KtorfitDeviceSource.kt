package ru.sangel.zaya.data.device.api

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.device.entities.CreateNewEventRequestEntity
import ru.sangel.zaya.data.device.entities.DeviceRequestEntity

class KtorfitDeviceSource(
    private val ktorfit: Ktorfit
) : DeviceSource, BaseKtorfitSource() {
    private val deviceApi = ktorfit.createDeviceApi()

    override suspend fun addDevice(macAddress: String) = wrapKtorfitExceptions {
        deviceApi.addDevice(
            DeviceRequestEntity(macAddress)
        )
    } as Unit

    override suspend fun deleteDevice(macAddress: String) = wrapKtorfitExceptions {
        deviceApi.deleteDevice(
            DeviceRequestEntity(macAddress)
        )
    } as Unit

    override suspend fun createNewEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    ) = wrapKtorfitExceptions {
        deviceApi.createNewEvent(CreateNewEventRequestEntity(startLatitude, startLongitude, calledSecurityGroup, calledUsers))
    } as Unit

    override suspend fun stopEvent() = wrapKtorfitExceptions {
        deviceApi.stopEvent()
    } as Unit

    override suspend fun getEvent() = wrapKtorfitExceptions {
        deviceApi.getEvent()
    } as Unit
}