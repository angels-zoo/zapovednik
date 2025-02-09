package ru.sangel.zaya.data.auth.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthPhoneRequestEntity(
    @SerialName("phone")
    val phone: String,
)