package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PassportRequestEntity(
    @SerialName("name")
    val name: String?,
    @SerialName("surname")
    val surname: String?,
    @SerialName("patronymic")
    val patronymic: String? = null,
    @SerialName("passport_series")
    val passportSeries: String?,
    @SerialName("passport_number")
    val passportNumber: String?,
    @SerialName("passport_agency")
    val passportAgency: String?,
    @SerialName("passport_code")
    val passportCode: String?,
    @SerialName("passport_address")
    val passportAddress: String?,
)