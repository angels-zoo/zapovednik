package ru.sangel.zaya.data.map.source

import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventsDto
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.util.currentTimeMillis

class StubMapSource : MapSource {

    private data class Point(val latitude: Double, val longitude: Double)

    private val eventIds = listOf("event1", "event2")
    private val initialPositions = mapOf(
        "event1" to Point(60.002, 60.002), // North-East
        "event2" to Point(59.998, 59.998)  // South-West
    )

    private val startTime = currentTimeMillis()

    override suspend fun observeHelp(myLocation: LocationEntity): EventsDto {
        return EventsDto(eventIds)
    }

    override suspend fun getEventStatus(eventId: String): EventStatusDto {
        val now = currentTimeMillis()
        val elapsed = now - startTime

        val original = initialPositions[eventId] ?: Point(60.0, 60.0)

        // Move event1 after 10s; animate it over 5s (~500m shift)
        if (eventId == "event1" && elapsed > 10_000) {
            val progress = ((elapsed - 10_000).coerceAtMost(5_000)).toFloat() / 5_000f

            val movedLat = original.latitude + 0.0045 * progress
            val movedLon = original.longitude + 0.0045 * progress

            return EventStatusDto(movedLat.toFloat(), movedLon.toFloat(), eventId)
        }

        // event2 remains static
        return EventStatusDto(original.latitude.toFloat(), original.longitude.toFloat(), eventId)
    }

    // No-op implementations for the rest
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
}

