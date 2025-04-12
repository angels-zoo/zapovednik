package ru.sangel.zaya.data.auth

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.auth.entities.AuthPhoneRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeRequestEntity
import ru.sangel.zaya.data.auth.entities.CheckCodeResponseEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenRequestEntity
import ru.sangel.zaya.data.auth.entities.GetAccessTokenResponseEntity
import ru.sangel.zaya.data.auth.entities.RegistrationRequestEntity
import ru.sangel.zaya.data.auth.entities.RegistrationResponseEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoRequestEntity
import ru.sangel.zaya.data.auth.entities.UploadPhotoResponseEntity
import ru.sangel.zaya.data.settings.AppPrefs

class KtorfitAuthSource(
    private val ktorfit: Ktorfit,
) : BaseKtorfitSource(),
    AuthSource {
    private val authApi = ktorfit.createAuthApi()

    override suspend fun authPhone(phone: String) =
        wrapKtorfitExceptions {
            authApi.authPhone(AuthPhoneRequestEntity(phone))
        } as Unit

    override suspend fun checkCode(
        phone: String,
        code: String,
    ) : CheckCodeResponseEntity  =
        wrapKtorfitExceptions {
            authApi.checkCode(CheckCodeRequestEntity(phone, code))
        } as CheckCodeResponseEntity

    override suspend fun uploadPhoto(image: String): UploadPhotoResponseEntity =
        wrapKtorfitExceptions {
            authApi.uploadPhoto(UploadPhotoRequestEntity(image))
        } as UploadPhotoResponseEntity

    override suspend fun registration(
        registrationToken: String,
        name: String,
        surname: String,
        patronymic: String?,
        phone: String,
        email: String?,
    ): RegistrationResponseEntity = wrapKtorfitExceptions {
        authApi.registration(
            RegistrationRequestEntity(
                registrationToken,
                name,
                surname,
                patronymic,
                phone,
                email,
            )
        )
    } as RegistrationResponseEntity

    override suspend fun updateCode(phone: String) =
        wrapKtorfitExceptions {
            authApi.updateCode(AuthPhoneRequestEntity(phone))
        } as Unit

    override suspend fun getAccessToken(refreshToken: String): GetAccessTokenResponseEntity =
        wrapKtorfitExceptions {
            authApi.getAccessToken(GetAccessTokenRequestEntity(refreshToken))
        } as GetAccessTokenResponseEntity

}
