package ru.sangel.zaya.data.auth

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query
import ru.sangel.zaya.API_VERSION
import ru.sangel.zaya.data.auth.entities.AuthPhoneRequestEntity
import ru.sangel.zaya.data.auth.entities.AuthPhoneResponseEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenRequestEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationRequestEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity

interface AuthApi {
    @POST("api/$API_VERSION/auth/send_code")
    suspend fun authPhone(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): AuthPhoneResponseEntity

    @POST("api/$API_VERSION/auth/check_code")
    suspend fun checkCode(
        @Body checkCodeRequestEntity: CheckCodeRequestEntity,
    ): CheckCodeResponseEntity

    @POST("api/$API_VERSION/client/upload_photo")
    suspend fun uploadPhoto(
        @Body uploadPhotoRequestEntity: UploadPhotoRequestEntity,
    ): UploadPhotoResponseEntity

    @POST("api/$API_VERSION/auth/registration")
    suspend fun registration(
        @Body registrationRequestEntity: RegistrationRequestEntity,
    ): RegistrationResponseEntity

    @POST("api/$API_VERSION/auth/send_code")
    suspend fun updateCode(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    ): AuthPhoneResponseEntity

    @POST("api/$API_VERSION/auth/get_access")
    suspend fun getAccessToken(
        @Body getAccessTokenRequestEntity: GetAccessTokenRequestEntity,
    ): GetAccessTokenResponseEntity

}
