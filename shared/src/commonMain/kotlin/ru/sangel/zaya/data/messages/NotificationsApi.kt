package ru.sangel.zaya.data.messages

import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse

interface NotificationsApi {
    @POST("/api/notifications/send-in-danger")
    suspend fun sendInDanger() : HttpResponse

    @POST("/api/notifications/send-saving")
    suspend fun sendSaving(): HttpResponse

    @POST("/api/notifications/send-ok")
    suspend fun sendOk(): HttpResponse
}
