package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EditAccountRequestEntity(
    @SerialName("name")
    val name: String?,
    @SerialName("surname")
    val surname: String?,
    @SerialName("patronymic")
    val patronymic: String?,
    @SerialName("access_token")
    val accessToken: String,
)
