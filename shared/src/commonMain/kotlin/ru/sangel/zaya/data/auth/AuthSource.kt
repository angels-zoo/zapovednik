package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity

interface AuthSource {
    suspend fun authPhone(
        phone: String,
    )

    suspend fun checkCode(
        phone: String,
        code: String,
    ): CheckCodeResponseEntity

    suspend fun uploadPhoto(
        image: String,
    ): UploadPhotoResponseEntity

    suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
    ): RegistrationResponseEntity

    suspend fun updateCode(
        phone: String,
    )

    suspend fun getAccessToken(
        refreshToken: String,
    ): GetAccessTokenResponseEntity
}
