package ru.sangel.auth.domain.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CheckCodeRequestEntity(
    @SerialName("phone")
    val phone: String,
    @SerialName("code")
    val code: String,
)
