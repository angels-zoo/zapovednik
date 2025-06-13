package ru.sangel.zaya.data.map.repo

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventsDto
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.map.source.MapSource

class MapRepositoryImpl(
    private val mapSource: MapSource
) : MapRepository {

    override suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    ) {
        mapSource.createEvent(
            startLatitude = startLatitude,
            startLongitude = startLongitude,
            calledSecurityGroup = calledSecurityGroup,
            calledUsers = calledUsers
        )
    }

    override suspend fun deleteMyEvent() {
        mapSource.deleteMyEvent()
    }

    override suspend fun getMyEvent() {
        mapSource.getMyEvent()
    }

    override suspend fun observeHelp(myLocation: LocationEntity): EventsDto {
        return mapSource.observeHelp(myLocation)
    }

    override suspend fun joinEvent(eventId: String) {
        mapSource.joinEvent(eventId)
    }

    override suspend fun leaveEvent(eventId: String) {
        mapSource.leaveEvent(eventId)
    }

    override suspend fun getEventStatus(eventId: String): EventStatusDto {
        return mapSource.getEventStatus(eventId)
    }

    override val nearUsers: Flow<List<UserEntity>> = flowOf()
}