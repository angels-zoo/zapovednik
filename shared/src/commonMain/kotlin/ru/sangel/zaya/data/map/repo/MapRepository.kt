package ru.sangel.zaya.data.map.repo

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.data.entities.UserEntity

interface MapRepository {

    suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    )
    suspend fun deleteMyEvent()
    suspend fun getMyEvent()
    suspend fun joinEvent(eventId: String)
    suspend fun leaveEvent(eventId: String)
    suspend fun getEventStatus(eventId: String)

    val nearUsers: Flow<List<UserEntity>>
}