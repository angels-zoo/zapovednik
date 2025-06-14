package ru.sangel.auth.domain

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.auth.domain.entities.AuthPhoneRequestEntity
import ru.sangel.auth.domain.entities.CheckCodeRequestEntity
import ru.sangel.auth.contract.CheckCodeResponseEntity
import ru.sangel.auth.domain.entities.GetAccessTokenRequestEntity
import ru.sangel.auth.domain.entities.GetAccessTokenResponseEntity
import ru.sangel.auth.domain.entities.RegistrationRequestEntity
import ru.sangel.auth.domain.entities.RegistrationResponseEntity
import ru.sangel.auth.domain.entities.UploadPhotoRequestEntity
import ru.sangel.auth.domain.entities.UploadPhotoResponseEntity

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
    ) : CheckCodeResponseEntity =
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
