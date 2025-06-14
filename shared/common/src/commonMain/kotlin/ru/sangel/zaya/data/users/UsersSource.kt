package ru.sangel.zaya.data.users

import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.users.entities.PassportResponseEntity
import ru.sangel.zaya.data.users.entities.UserInfoResponseEntity


interface UsersSource {

    suspend fun getInfo(): UserInfoResponseEntity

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

    suspend fun editPassport(
        name: String?,
        surname: String?,
        patronymic: String?,
        passportSeries: String?,
        passportNumber: String?,
        passportAgency: String?,
        passportCode: String?,
        passportAddress: String?,
    )

    suspend fun getPassport() : PassportResponseEntity
}
