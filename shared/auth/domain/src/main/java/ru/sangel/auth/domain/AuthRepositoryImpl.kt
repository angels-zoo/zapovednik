package ru.sangel.auth.domain

import kotlinx.coroutines.flow.first
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.contract.CheckCodeResponseEntity
import ru.sangel.zaya.AuthException
import ru.sangel.zaya.TokenExpiredException
import ru.sangel.zaya.TokenNotFoundException
import ru.sangel.zaya.data.settings.AppPrefs
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class AuthRepositoryImpl(
    private val authSource: AuthSource,
    private val appPrefs: AppPrefs,
) : AuthRepository {

    private suspend fun saveLoginData(
        tokens: ru.sangel.auth.contract.AuthTokens,
    ) {
        tokens.accessToken?.let {
            appPrefs.setValue(AppPrefs.ACCESS_TOKEN, it)
        }
        tokens.refreshToken?.let {
            appPrefs.setValue(AppPrefs.REFRESH_TOKEN, it)
        }
    }

    override suspend fun authPhone(phone: String): Result<Unit> {
        return try {
            authSource.authPhone(phone)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun checkCode(
        phone: String,
        code: String
    ): Result<CheckCodeResponseEntity> {
        return try {
            val response = authSource.checkCode(phone, code)
            if (response.is_authorized) {
                val accessToken = response.accessToken ?: throw AuthException()
                val refreshToken = response.refreshToken ?: throw AuthException()
                saveLoginData(ru.sangel.auth.contract.AuthTokens(accessToken, refreshToken))
            }
            Result.success(
                CheckCodeResponseEntity(
                    response.is_authorized,
                    response.registrationToken
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun uploadPhoto(image: String): Result<Uuid> {
        return try {
            val response = authSource.uploadPhoto(image)
            Result.success(Uuid.parse(response.photoId))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
    ): Result<ru.sangel.auth.contract.AuthTokens> {
        return try {
            val response = authSource.registration(
                registrationToken,
                name,
                surname,
                patronymic,
                phone,
                email,
            )

            val accessToken = response.accessToken ?: throw AuthException()
            val refreshToken = response.refreshToken ?: throw AuthException()

            val tokens = ru.sangel.auth.contract.AuthTokens(accessToken, refreshToken)

            saveLoginData(tokens)

            Result.success(tokens)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateCode(phone: String): Result<Unit> {
        return try {
            authSource.updateCode(phone)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAccessToken(): Result<ru.sangel.auth.contract.AuthTokens> {
        return try {
            val refreshToken = appPrefs.getValue(AppPrefs.REFRESH_TOKEN, null).first()
                ?: throw TokenNotFoundException()
            val response = authSource.getAccessToken(refreshToken)

            val accessToken = response.accessToken ?: throw TokenExpiredException()
            val newRefreshToken = response.refreshToken ?: throw TokenExpiredException()

            val tokens = ru.sangel.auth.contract.AuthTokens(accessToken, newRefreshToken)

            saveLoginData(tokens)

            Result.success(tokens)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
