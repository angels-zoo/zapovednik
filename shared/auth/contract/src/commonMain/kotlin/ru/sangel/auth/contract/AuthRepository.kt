package ru.sangel.auth.contract

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface AuthRepository {

    suspend fun authPhone(phone: String) : Result<Unit>

    suspend fun checkCode(phone: String, code: String): Result<CheckCodeResponseEntity>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun uploadPhoto(image: String): Result<Uuid>

    /**
     * @param login Для zaya: email, для wolfpack: organizationCode
     */
    suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        login: String
    ): Result<AuthTokens>

    suspend fun updateCode(phone: String) : Result<Unit>

    suspend fun getAccessToken(): Result<AuthTokens>
}