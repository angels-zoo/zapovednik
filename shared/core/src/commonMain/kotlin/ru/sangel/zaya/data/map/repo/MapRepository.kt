package ru.sangel.zaya.data.map.repo

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventsDto
import ru.sangel.zaya.data.map.entities.LocationEntity

interface MapRepository {

    suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    )
    suspend fun deleteMyEvent()
    suspend fun getMyEvent()

    suspend fun observeHelp(myLocation: LocationEntity): EventsDto
    suspend fun joinEvent(eventId: String)
    suspend fun leaveEvent(eventId: String)
    suspend fun getEventStatus(eventId: String): EventStatusDto

    val nearUsers: Flow<List<UserEntity>>
}