package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity


interface UsersSource {
    suspend fun getNearUsers(): List<UserEntity>

    suspend fun setLocation(
        longitude: Double,
        latitude: Double,
    )


    suspend fun getMine(): UserEntity

    suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    )

    suspend fun editPhoto(
        photo: String
    )

    suspend fun setVisibilityType(
        visibilityType: String
    )
}
