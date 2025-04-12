package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity

class StubAuthSource : AuthSource {

    override suspend fun authPhone(phone: String){}

    override suspend fun checkCode(phone: String, code: String): CheckCodeResponseEntity {
        return CheckCodeResponseEntity(false, "access_token", "refresh_token")
    }

    override suspend fun uploadPhoto(image: String):UploadPhotoResponseEntity {
        return UploadPhotoResponseEntity("photo_id_stub")
    }

    override suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
    ): RegistrationResponseEntity {
        return RegistrationResponseEntity("access_token", "refresh_token")
    }

    override suspend fun updateCode(phone: String) {}

    override suspend fun getAccessToken(refreshToken: String): GetAccessTokenResponseEntity {
        return GetAccessTokenResponseEntity("new_refresh_token_stub", "new_access_token_stub")
    }
}
