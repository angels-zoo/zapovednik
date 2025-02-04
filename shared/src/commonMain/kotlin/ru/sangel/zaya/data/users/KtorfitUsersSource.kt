package ru.sangel.zaya.data.users

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.entities.VisibilityType
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.users.entities.EditAccountRequestEntity
import ru.sangel.zaya.data.users.entities.EditPhotoRequestEntity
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
        patronymic: String?,
        accessToken: String
    ) = wrapKtorfitExceptions {
        userApi.editAccount(EditAccountRequestEntity(name, surname, patronymic, accessToken))
    } as Unit

    override suspend fun editPhoto(
        photo: String,
        accessToken: String
    ) = wrapKtorfitExceptions {
        userApi.editPhoto(EditPhotoRequestEntity(photo, accessToken))
    } as Unit

    override suspend fun setVisibilityType(visibilityType: VisibilityType, accessToken: String) =
        wrapKtorfitExceptions {
            userApi.setVisibilityType(SetVisibilityTypeRequestEntity(visibilityType, accessToken))
        } as Unit
}
