package ru.sangel.auth.domain.wolfpack

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.auth.domain.entities.AuthPhoneRequestEntity
import ru.sangel.auth.domain.entities.CheckCodeRequestEntity
import ru.sangel.auth.domain.entities.GetAccessTokenRequestEntity
import ru.sangel.auth.domain.entities.UploadPhotoRequestEntity
import ru.sangel.auth.domain.entities.WolfRegistrationRequestEntity

interface WolfAuthApi {
    @POST("auth/sg/send_code")
    suspend fun authPhone(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): HttpResponse

    @POST("auth/sg/check_code")
    suspend fun checkCode(
        @Body checkCodeRequestEntity: CheckCodeRequestEntity,
    ): HttpResponse

    @POST("auth/sg/upload_photo")
    suspend fun uploadPhoto(
        @Body uploadPhotoRequestEntity: UploadPhotoRequestEntity,
    ): HttpResponse

    @POST("auth/sg/registration")
    suspend fun registration(
        @Body registrationRequestEntity: WolfRegistrationRequestEntity,
    ): HttpResponse

    @POST("auth/sg/send_code")
    suspend fun updateCode(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): HttpResponse

    @POST("auth/sg/get_access")
    suspend fun getAccessToken(
        @Body getAccessTokenRequestEntity: GetAccessTokenRequestEntity,
    ): HttpResponse
}