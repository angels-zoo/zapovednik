package ru.sangel.zaya.data.auth

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.auth.entities.AuthPhoneRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeRequestEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenRequestEntity
import ru.sangel.zaya.data.auth.entities.RegistrationRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoRequestEntity

interface   AuthApi {
    @POST("auth/send_code")
    suspend fun authPhone(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): HttpResponse

    @POST("auth/check_code")
    suspend fun checkCode(
        @Body checkCodeRequestEntity: CheckCodeRequestEntity,
    ): HttpResponse

    @POST("client/upload_photo")
    suspend fun uploadPhoto(
        @Body uploadPhotoRequestEntity: UploadPhotoRequestEntity,
    ): HttpResponse

    @POST("auth/registration")
    suspend fun registration(
        @Body registrationRequestEntity: RegistrationRequestEntity,
    ): HttpResponse

    @POST("auth/send_code")
    suspend fun updateCode(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): HttpResponse

    @POST("auth/get_access")
    suspend fun getAccessToken(
        @Body getAccessTokenRequestEntity: GetAccessTokenRequestEntity,
    ): HttpResponse

}
