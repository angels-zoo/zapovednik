package ru.sangel.zaya.data.device.api

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.device.entities.CreateNewEventRequestEntity
import ru.sangel.zaya.data.device.entities.DeviceRequestEntity

interface DeviceApi {

    @POST("/api/device/add")
    suspend fun addDevice(
        @Body deviceRequestEntity: DeviceRequestEntity
    ) : HttpResponse


    @POST("/api/device/delete")
    suspend fun deleteDevice(
        @Body deviceRequestEntity: DeviceRequestEntity
    ): HttpResponse

    @POST("/my_devices/new_event")
    suspend fun createNewEvent(
        @Body createNewEventRequestEntity: CreateNewEventRequestEntity
    ): HttpResponse

    @DELETE("/my_devices/stop_event")
    suspend fun stopEvent(): HttpResponse

    @GET("/my_devices/get_event")
    suspend fun getEvent(): HttpResponse
}
