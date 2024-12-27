package ru.sangel.zaya.data.device.api

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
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
}
