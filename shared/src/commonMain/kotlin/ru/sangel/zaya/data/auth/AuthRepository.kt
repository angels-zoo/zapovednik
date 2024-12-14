package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.AuthTokens
import java.util.UUID

interface AuthRepository {

    suspend fun authPhone(phone: String)

    suspend fun checkCode(phone: String, code: String): Boolean

    suspend fun uploadPhoto(image: String): UUID

    suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?,
    ): AuthTokens

    suspend fun updateCode(phone: String)

    suspend fun getAccessToken(): AuthTokens
}
