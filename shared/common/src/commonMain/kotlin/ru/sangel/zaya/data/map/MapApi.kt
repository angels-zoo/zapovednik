package ru.sangel.zaya.data.map

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.map.entities.EventStatusDto
import ru.sangel.zaya.data.map.entities.EventStatusRequestDto
import ru.sangel.zaya.data.map.entities.LocationEntity

interface MapApi {

    @POST("maps/send_location")
    suspend fun sendLocation(
        @Body locationEntity: LocationEntity
    ): HttpResponse

    @POST("maps/observe_help")
    suspend fun observeHelp(
        @Body locationEntity: LocationEntity
    ): HttpResponse

    @POST("maps/get_event_status")
    suspend fun getEventStatus(
        @Body eventStatusRequestDto: EventStatusRequestDto
    ): HttpResponse

    @POST("maps/join_event")
    suspend fun joinEvent(
        @Body eventId: String
    ): HttpResponse

    @POST("maps/leave_event")
    suspend fun leaveEvent(
        @Body eventId: String
    ): HttpResponse
}