package ru.sangel.zaya.data.auth

import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity
import java.util.UUID

class StubAuthSource : AuthSource {

    override suspend fun authPhone(phone: String) {}

    override suspend fun checkCode(phone: String, code: String): CheckCodeResponseEntity =
        CheckCodeResponseEntity("access_token_stub","refresh_token_stub")

    override suspend fun uploadPhoto(image: String): UploadPhotoResponseEntity =
        UploadPhotoResponseEntity("")

    override suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?
    ): Boolean = true

    override suspend fun updateCode(phone: String) {}

    override suspend fun getAccessToken(refreshToken: String): GetAccessTokenResponseEntity =
        GetAccessTokenResponseEntity("new_refresh_token_stub", "new_access_token_stub")
}
