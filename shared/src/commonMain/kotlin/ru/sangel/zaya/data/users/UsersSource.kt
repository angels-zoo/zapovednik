package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.entities.VisibilityType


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
        patronymic: String?,
        accessToken: String
    )

    suspend fun editPhoto(
        photo: String,
        accessToken: String
    )

    suspend fun setVisibilityType(
        visibilityType: VisibilityType,
        accessToken: String
    )
}
