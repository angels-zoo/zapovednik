package ru.sangel.zaya.data.users

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.isActive
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity

class UsersRemoteRepositoryImpl(
    private val usersSource: UsersSource,
) : UsersRemoteRepository {

    override val nearUsers: Flow<List<UserEntity>> =
        flow {
            while (currentCoroutineContext().isActive) {
                val nearby = usersSource.getNearUsers()
                emit(nearby)
                delay(5)
            }
        }.flowOn(Dispatchers.IO)

    override suspend fun setMineLocation(
        latitude: Double,
        longitude: Double,
    ) {
        usersSource.setLocation(latitude, longitude)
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
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
