package ru.sangel.zaya.data.auth

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query
import ru.sangel.zaya.API_VERSION
import ru.sangel.zaya.data.auth.entities.AuthPhoneRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenRequestEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity

interface AuthApi {
    @POST("api/$API_VERSION/client/auth_phone")
    suspend fun authPhone(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    )

    @POST("api/$API_VERSION/client/check_code")
    suspend fun checkCode(
        @Body checkCodeRequestEntity: CheckCodeRequestEntity,
    ): CheckCodeResponseEntity

    @POST("api/$API_VERSION/client/upload_photo")
    suspend fun uploadPhoto(
        @Body uploadPhotoRequestEntity: UploadPhotoRequestEntity,
    ): UploadPhotoResponseEntity

    @POST("api/$API_VERSION/client/registration")
    suspend fun registration(
        @Body registrationRequestEntity: RegistrationRequestEntity,
    ): Boolean

    @POST("api/$API_VERSION/client/update_code")
    suspend fun updateCode(
        @Body authPhoneRequestEntity: AuthPhoneRequestEntity,
    )

    @GET("api/$API_VERSION/client/get_access_tocken")
    suspend fun getAccessToken(
        @Query getAccessTokenRequestEntity: GetAccessTokenRequestEntity,
    ): GetAccessTokenResponseEntity

}
