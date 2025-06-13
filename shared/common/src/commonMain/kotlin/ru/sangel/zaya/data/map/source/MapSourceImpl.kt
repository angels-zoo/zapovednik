package ru.sangel.zaya.data.map.source

import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.device.api.DeviceApi
import ru.sangel.zaya.data.device.entities.CreateNewEventRequestEntity
import ru.sangel.zaya.data.map.MapApi
import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventStatusRequestDto
import ru.sangel.zaya.data.map.entities.EventsDto
import ru.sangel.zaya.data.map.entities.LocationEntity

class MapSourceImpl(
    private val deviceApi: DeviceApi,
    private val mapApi: MapApi
) : MapSource, BaseKtorfitSource() {

    override suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    ) = wrapKtorfitExceptions {
        deviceApi.createNewEvent(
            CreateNewEventRequestEntity(
                startLatitude, startLongitude, calledSecurityGroup, calledUsers
            )
        )
    } as Unit

    override suspend fun deleteMyEvent() = wrapKtorfitExceptions {
        deviceApi.stopEvent()
    } as Unit

    override suspend fun getMyEvent() = wrapKtorfitExceptions {
        deviceApi.getEvent()
    } as Unit

    override suspend fun observeHelp(myLocation: LocationEntity): EventsDto = wrapKtorfitExceptions {
        mapApi.observeHelp(myLocation)
    } as EventsDto

    override suspend fun joinEvent(eventId: String) = wrapKtorfitExceptions {
        mapApi.joinEvent(eventId)
    } as Unit

    override suspend fun leaveEvent(eventId: String) = wrapKtorfitExceptions {
        mapApi.leaveEvent(eventId)
    } as Unit

    override suspend fun getEventStatus(eventId: String) = wrapKtorfitExceptions {
        mapApi.getEventStatus(EventStatusRequestDto(eventId))
    } as EventStatusDto
}