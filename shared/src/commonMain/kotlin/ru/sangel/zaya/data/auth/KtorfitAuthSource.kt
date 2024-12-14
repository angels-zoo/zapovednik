package ru.sangel.zaya.data.auth

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.auth.entities.AuthPhoneRequestEntity
import ru.sangel.zaya.data.auth.entities.AuthPhoneResponseEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenRequestEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationRequestEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity
import java.util.UUID

class KtorfitAuthSource(
    private val ktorfit: Ktorfit,
) : BaseKtorfitSource(),
    AuthSource {
    private val authApi = ktorfit.createAuthApi()

    override suspend fun authPhone(phone: String): AuthPhoneResponseEntity =
        wrapKtorfitExceptions {
            authApi.authPhone(AuthPhoneRequestEntity(phone))
        }

    override suspend fun checkCode(
        phone: String,
        code: String,
    ): CheckCodeResponseEntity = wrapKtorfitExceptions {
        authApi.checkCode(CheckCodeRequestEntity(phone, code))
    }

    override suspend fun uploadPhoto(image: String): UploadPhotoResponseEntity =
        wrapKtorfitExceptions {
            authApi.uploadPhoto(UploadPhotoRequestEntity(image))
        }

    override suspend fun registration(
        accessToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
        photoId: UUID?,
    ): RegistrationResponseEntity =
        wrapKtorfitExceptions {
            authApi.registration(
                RegistrationRequestEntity(
                    accessToken,
                    name,
                    surname,
                    patronymic,
                    phone,
                    email,
                    photoId?.toString(),
                ),
            )
        }

    override suspend fun updateCode(phone: String): AuthPhoneResponseEntity =
        wrapKtorfitExceptions {
            authApi.updateCode(AuthPhoneRequestEntity(phone))
        }

    override suspend fun getAccessToken(refreshToken: String): GetAccessTokenResponseEntity =
        wrapKtorfitExceptions {
            authApi.getAccessToken(GetAccessTokenRequestEntity(refreshToken))
        }

}
