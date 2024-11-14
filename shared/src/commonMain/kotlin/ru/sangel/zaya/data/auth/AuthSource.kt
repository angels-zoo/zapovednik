package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity
import java.util.UUID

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
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?,
    ): Boolean

    suspend fun updateCode(
        phone: String,
    )

    suspend fun getAccessToken(
        refreshToken: String,
    ): GetAccessTokenResponseEntity
}
