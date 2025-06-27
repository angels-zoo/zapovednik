package ru.sangel.auth.domain.zaya

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.auth.domain.entities.AuthPhoneRequestEntity
import ru.sangel.auth.domain.entities.CheckCodeRequestEntity
import ru.sangel.auth.domain.entities.GetAccessTokenRequestEntity
import ru.sangel.auth.domain.entities.RegistrationRequestEntity
import ru.sangel.auth.domain.entities.UploadPhotoRequestEntity

interface ZayaAuthApi {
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
