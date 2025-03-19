package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity

class StubUsersSource : UsersSource {
    override suspend fun getNearUsers(): List<UserEntity> = emptyList()
    override suspend fun setLocation(longitude: Double, latitude: Double) {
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

    override suspend fun getPassport(): PassportRequestEntity {
        return PassportRequestEntity("name", "surname", "patronymic", "1234", "123456", "passportAgency", "123-123", "passportAddress")
    }
}