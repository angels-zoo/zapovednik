package ru.sangel.zaya.data.auth.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class RegistrationRequestEntity(
    @SerialName("accessToken")
    val accessToken: String,
    @SerialName("name")
    val name: String,
    @SerialName("surname")
    val surname: String,
    @SerialName("patronymic")
    val patronymic: String? = null,
    @SerialName("phone")
    val phone: String,
    @SerialName("email")
    val email: String? = null,
    @SerialName("photo_id")
    val photoId: String? = null,
)