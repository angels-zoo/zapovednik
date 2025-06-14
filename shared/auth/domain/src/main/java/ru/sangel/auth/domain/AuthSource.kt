package ru.sangel.auth.domain

import ru.sangel.auth.contract.CheckCodeResponseEntity
import ru.sangel.auth.domain.entities.GetAccessTokenResponseEntity
import ru.sangel.auth.domain.entities.RegistrationResponseEntity
import ru.sangel.auth.domain.entities.UploadPhotoResponseEntity

interface AuthSource {
    suspend fun authPhone(
        phone: String,
    )

    suspend fun checkCode(
        phone: String,
        code: String,
    ): ru.sangel.auth.contract.CheckCodeResponseEntity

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
