package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity
import ru.sangel.zaya.data.users.entities.UserInfoEntity

class UsersRemoteRepositoryImpl(
    private val usersSource: UsersSource
) : UsersRemoteRepository {
    override suspend fun getInfo(): Result<UserInfoEntity> {
        return try {
            val response = usersSource.getInfo()
            Result.success(response.user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMine(): UserEntity {
        return usersSource.getMine()
    }

    override suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?
    ) : Result<Unit> {
        return try {
            usersSource.editAccount(name, surname, patronymic)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun editPhoto(photo: String): Result<Unit> {
        return try {
            usersSource.editPhoto(photo)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun setVisibilityType(
        visibilityType: String) : Result<Unit> {
        return try {
            usersSource.setVisibilityType(visibilityType)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun editPassport(
        name: String?,
        surname: String?,
        patronymic: String?,
        passportSeries: String?,
        passportNumber: String?,
        passportAgency: String?,
        passportCode: String?,
        passportAddress: String?
    ): Result<Unit> {
        return try {
            usersSource.editPassport(
                name,
                surname,
                patronymic,
                passportSeries,
                passportNumber,
                passportAgency,
                passportCode,
                passportAddress
            )
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPassport(): Result<PassportRequestEntity> {
        return try {
            val response = usersSource.getPassport()
            Result.success(response.passport)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
