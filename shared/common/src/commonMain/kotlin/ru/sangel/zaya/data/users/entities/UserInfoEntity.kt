package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class UserInfoEntity(
    @SerialName("name")
    val name: String?,
    @SerialName("surname")
    val surname: String?,
    @SerialName("patronymic")
    val patronymic: String? = null,
    @SerialName("phone")
    val phone: String?,
    @SerialName("email")
    val email: String?,
    @SerialName("photo_id")
    val photoId: String? = null,
)