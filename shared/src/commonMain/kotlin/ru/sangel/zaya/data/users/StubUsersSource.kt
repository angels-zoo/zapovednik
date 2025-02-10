package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity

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

}