package ru.sangel.zaya.data.users

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.isActive
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.entities.VisibilityType

class UsersRepositoryImpl(
    private val usersSource: UsersSource,
) : UsersRepository {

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
        longtitude: Double,
    ) {
        usersSource.setLocation(latitude, longtitude)
    }


    override suspend fun getMine(): UserEntity {
        return usersSource.getMine()
    }

    override suspend fun editAccount(
        name: String?,
        surname: String?,
        patronymic: String?,
        accessToken: String
    ) : Result<Unit> {
        return try {
            usersSource.editAccount(name, surname, patronymic, accessToken)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun editPhoto(photo: String, accessToken: String): Result<Unit> {
        return try {
            usersSource.editPhoto(photo, accessToken)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun setVisibilityType(
        visibilityType: VisibilityType,
        accessToken: String) : Result<Unit> {
        return try {
            usersSource.setVisibilityType(visibilityType, accessToken)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
