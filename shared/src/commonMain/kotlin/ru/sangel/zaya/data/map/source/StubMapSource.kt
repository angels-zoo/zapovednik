package ru.sangel.zaya.data.map.source

class StubMapSource : MapSource {
    override suspend fun createEvent(
        startLatitude: Double,
        startLongitude: Double,
        calledSecurityGroup: Boolean,
        calledUsers: Boolean
    ) {}

    override suspend fun deleteMyEvent() {}

    override suspend fun getMyEvent() {}

    override suspend fun joinEvent(eventId: String) {}

    override suspend fun leaveEvent(eventId: String) {}

    override suspend fun getEventStatus(eventId: String) {}
}