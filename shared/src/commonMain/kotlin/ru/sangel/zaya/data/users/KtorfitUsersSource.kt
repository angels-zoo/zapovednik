package ru.sangel.zaya.data.users

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.users.entities.EditAccountRequestEntity
import ru.sangel.zaya.data.users.entities.EditPhotoRequestEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity
import ru.sangel.zaya.data.users.entities.SetVisibilityTypeRequestEntity

class KtorfitUsersSource(
    private val ktorfit: Ktorfit,
) : BaseKtorfitSource(),
    UsersSource {
    private val userApi = ktorfit.createUserApi()

    override suspend fun getNearUsers(): List<UserEntity> =
        wrapKtorfitExceptions {
            userApi.getNearestUser()
        }

    override suspend fun setLocation(
        longitude: Double,
        latitude: Double,
    ) = wrapKtorfitExceptions {
        userApi.updateCoordinates(LocationEntity(latitude, longitude))
    } as Unit

    override suspend fun getMine(): UserEntity =
        wrapKtorfitExceptions {
            userApi.getMyUser()
        }

    override suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    ) = wrapKtorfitExceptions {
        userApi.editAccount(EditAccountRequestEntity(name, surname, patronymic))
    } as Unit

    override suspend fun editPhoto(
        photo: String
    ) = wrapKtorfitExceptions {
        userApi.editPhoto(EditPhotoRequestEntity(photo))
    } as Unit

    override suspend fun setVisibilityType(visibilityType: String) =
        wrapKtorfitExceptions {
            userApi.setVisibilityType(SetVisibilityTypeRequestEntity(visibilityType))
        } as Unit

    override suspend fun editPassport(
        name: String?,
        surname: String?,
        patronymic: String?,
        passportSeries: String?,
        passportNumber: String?,
        passportAgency: String?,
        passportCode: String?,
        passportAddress: String?
    ) = wrapKtorfitExceptions {
        userApi.editPassport(
            PassportRequestEntity(
                name,
                surname,
                patronymic,
                passportSeries,
                passportNumber,
                passportAgency,
                passportCode,
                passportAddress))
    } as Unit

    override suspend fun getPassport() : PassportRequestEntity = wrapKtorfitExceptions {
        userApi.getPassport()
    } as PassportRequestEntity
}
