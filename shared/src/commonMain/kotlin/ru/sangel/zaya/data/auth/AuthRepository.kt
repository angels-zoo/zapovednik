package ru.sangel.zaya.data.auth

import java.util.UUID

interface AuthRepository {

    suspend fun authPhone(phone: String)

    suspend fun checkCode(phone: String, code: String): AuthTokens

    suspend fun uploadPhoto(image: String): UUID

    suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?,
    ): Boolean

    suspend fun updateCode(phone: String)

    suspend fun getAccessToken(): AuthTokens




}
