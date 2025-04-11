package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.AuthTokens
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import java.util.UUID

interface AuthRepository {

    suspend fun authPhone(phone: String) : Result<Unit>

    suspend fun checkCode(phone: String, code: String): Result<CheckCodeResponseEntity>

    suspend fun uploadPhoto(image: String): Result<UUID>

    suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
    ): Result<AuthTokens>

    suspend fun updateCode(phone: String) : Result<Unit>

    suspend fun getAccessToken(): Result<AuthTokens>
}
