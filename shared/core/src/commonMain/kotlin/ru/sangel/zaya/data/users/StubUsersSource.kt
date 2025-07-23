package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity
import ru.sangel.zaya.data.users.entities.PassportResponseEntity
import ru.sangel.zaya.data.users.entities.UserInfoEntity
import ru.sangel.zaya.data.users.entities.UserInfoResponseEntity

class StubUsersSource : UsersSource {
    override suspend fun getInfo(): UserInfoResponseEntity{
        return UserInfoResponseEntity(UserInfoEntity("name", "surname", "patronymic", "89999999999", "123456@mail.ru"), false, null)
    }

    override suspend fun getMine(): UserEntity = UserEntity.stub()

    override suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    ) {}

    override suspend fun editPhoto(photo: String) {}

    override suspend fun setVisibilityType(visibilityType: String) {}
    override suspend fun editPassport(
        name: String?,
        surname: String?,
        patronymic: String?,
        passportSeries: String?,
        passportNumber: String?,
        passportAgency: String?,
        passportCode: String?,
        passportAddress: String?
    ) {}

    override suspend fun getPassport(): PassportResponseEntity {
        return PassportResponseEntity(PassportRequestEntity("name", "surname", "patronymic", "1234", "123456", "passportAgency", "123-123", "passportAddress"))
    }
}