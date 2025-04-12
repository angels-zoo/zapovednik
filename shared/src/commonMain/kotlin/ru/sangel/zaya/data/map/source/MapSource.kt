package ru.sangel.zaya.data.map.source

interface MapSource {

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
}