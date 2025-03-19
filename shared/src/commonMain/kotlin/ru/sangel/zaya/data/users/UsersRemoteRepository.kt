package ru.sangel.zaya.data.users

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity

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

    suspend fun editPassport(
        name: String?,
        surname: String?,
        patronymic: String?,
        passportSeries: String?,
        passportNumber: String?,
        passportAgency: String?,
        passportCode: String?,
        passportAddress: String?
    ): Result<Unit>

    suspend fun getPassport() : Result<PassportRequestEntity>
}
