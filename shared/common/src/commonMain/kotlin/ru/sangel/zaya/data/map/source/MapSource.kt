package ru.sangel.zaya.data.map.source

import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventsDto
import ru.sangel.zaya.data.map.entities.LocationEntity

interface MapSource {

    suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    )
    suspend fun deleteMyEvent()
    suspend fun getMyEvent()
    /**
     * UUID Event'ов кому нужна помощь
     */
    suspend fun observeHelp(myLocation: LocationEntity): EventsDto
    suspend fun joinEvent(eventId: String)
    suspend fun leaveEvent(eventId: String)
    suspend fun getEventStatus(eventId: String): EventStatusDto
}