package ru.sangel.zaya.data.auth

import android.media.Image
import kotlinx.coroutines.flow.first
import ru.sangel.zaya.AuthException
import ru.sangel.zaya.TokenExpiredException
import ru.sangel.zaya.TokenNotFoundException
import ru.sangel.zaya.UserNotFoundException
import ru.sangel.zaya.data.settings.AppPrefs
import java.util.UUID

class AuthRepositoryImpl(
    private val authSource: AuthSource,
    private val appPrefs: AppPrefs,
) : AuthRepository {

    private suspend fun saveLoginData(
        accessToken: String,
        refreshToken: String,
    ) {
        appPrefs.setValue(AppPrefs.ACCESS_TOKEN, accessToken)
        appPrefs.setValue(AppPrefs.REFRESH_TOKEN, refreshToken)
    }

    override suspend fun authPhone(phone: String) {
        authSource.authPhone(phone)
    }

    override suspend fun checkCode(phone: String, code: String): Pair<String, String>  {
        val response = authSource.checkCode(phone, code)
        if (response.error != null) throw AuthException()

        saveLoginData(
            response.accessToken,
            response.refreshToken,
        )
        return response.accessToken to response.refreshToken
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
    ): Boolean {
        return authSource.registration(
            accessToken,
            name,
            surname,
            patronymic,
            phone,
            email,
            photoId,
        )
    }

    override suspend fun updateCode(phone: String) {
        authSource.updateCode(phone)
    }

    override suspend fun getAccessToken(): Pair<String, String> {
        val refreshToken = appPrefs.getValue(AppPrefs.REFRESH_TOKEN, null).first()
            ?: throw TokenNotFoundException()
        val response = authSource.getAccessToken(refreshToken)
        if (response.error != null) {
            if (response.error == "Invalid refresh-token") {
                throw TokenExpiredException()
            } else {
                throw AuthException()
            }
        }
        appPrefs.setValue(AppPrefs.REFRESH_TOKEN, response.refreshToken)
        appPrefs.setValue(AppPrefs.ACCESS_TOKEN, response.accessToken)
        return response.refreshToken to response.accessToken

    }


}
