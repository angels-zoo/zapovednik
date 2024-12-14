package ru.sangel.zaya.data.auth

import kotlinx.coroutines.flow.first
import ru.sangel.zaya.AuthException
import ru.sangel.zaya.TokenExpiredException
import ru.sangel.zaya.TokenNotFoundException
import ru.sangel.zaya.data.auth.entities.AuthTokens
import ru.sangel.zaya.data.settings.AppPrefs
import java.util.UUID

class AuthRepositoryImpl(
    private val authSource: AuthSource,
    private val appPrefs: AppPrefs,
) : AuthRepository {

    private suspend fun saveLoginData(
        tokens: AuthTokens,
    ) {
        tokens.accessToken?.let {
            appPrefs.setValue(AppPrefs.ACCESS_TOKEN, it)
        }
        tokens.refreshToken?.let {
            appPrefs.setValue(AppPrefs.REFRESH_TOKEN, it)
        }
    }

    override suspend fun authPhone(phone: String) {
        authSource.authPhone(phone)
    }

    override suspend fun checkCode(phone: String, code: String): Boolean {
        val response = authSource.checkCode(phone, code)
        if (response.error == "400") throw AuthException(response.detail)

        return response.error == "200"
    }

    override suspend fun uploadPhoto(image: String): UUID {
        val response = authSource.uploadPhoto(image)
        return UUID.fromString(response.photoId)
    }

    override suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?
    ): AuthTokens {
        val response = authSource.registration(
            accessToken,
            name,
            surname,
            patronymic,
            phone,
            email,
            photoId,
        )
        if (response.error == "400") throw AuthException(response.detail)

        val accessToken = response.accessToken ?: throw AuthException()
        val refreshToken = response.refreshToken ?: throw AuthException()

        val tokens = AuthTokens(accessToken, refreshToken)

        saveLoginData(tokens)

        return tokens
    }

    override suspend fun updateCode(phone: String) {
        authSource.updateCode(phone)
    }

    override suspend fun getAccessToken(): AuthTokens {
        val refreshToken = appPrefs.getValue(AppPrefs.REFRESH_TOKEN, null).first()
            ?: throw TokenNotFoundException()
        val response = authSource.getAccessToken(refreshToken)
        if (response.error == "400" || response.error == "401") throw TokenExpiredException(response.detail)

        val accessToken = response.accessToken ?: throw TokenExpiredException()
        val newRefreshToken = response.refreshToken ?: throw TokenExpiredException()

        val tokens = AuthTokens(accessToken, newRefreshToken)

        saveLoginData(tokens)

        return tokens
    }
}
