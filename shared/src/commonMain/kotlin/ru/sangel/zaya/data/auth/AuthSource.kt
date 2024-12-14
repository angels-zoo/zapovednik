package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.AuthPhoneResponseEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity
import java.util.UUID

interface AuthSource {
    suspend fun authPhone(
        phone: String,
    ) : AuthPhoneResponseEntity

    suspend fun checkCode(
        phone: String,
        code: String,
    ): CheckCodeResponseEntity

    suspend fun uploadPhoto(
        image: String,
    ): UploadPhotoResponseEntity

    suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?,
    ): RegistrationResponseEntity

    suspend fun updateCode(
        phone: String,
    ) : AuthPhoneResponseEntity

    suspend fun getAccessToken(
        refreshToken: String,
    ): GetAccessTokenResponseEntity
}
