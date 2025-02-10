package ru.sangel.zaya.data.users

import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    val nearUsers: Flow<List<ru.sangel.zaya.data.entities.UserEntity>>

    /**
     * Отправляет на сервер местоположение пользователя
     */
    suspend fun setMineLocation(
        latitude: Double,
        longtitude: Double,
    )


    suspend fun getMine(): ru.sangel.zaya.data.entities.UserEntity

    suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    ) : Result<Unit>

    suspend fun editPhoto(
        photo: String
    ): Result<Unit>

    suspend fun setVisibilityType(
        visibilityType: String
    ): Result<Unit>
}
