package ru.sangel.zaya.data.users

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.data.entities.UserEntity

interface UsersRemoteRepository {
    val nearUsers: Flow<List<UserEntity>>

    /**
     * Отправляет на сервер местоположение пользователя
     */
    suspend fun setMineLocation(
        latitude: Double,
        longitude: Double,
    )

    suspend fun getMine(): UserEntity

    suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    ): Result<Unit>

    suspend fun editPhoto(
        photo: String
    ): Result<Unit>

    suspend fun setVisibilityType(
        visibilityType: String
    ): Result<Unit>
}
