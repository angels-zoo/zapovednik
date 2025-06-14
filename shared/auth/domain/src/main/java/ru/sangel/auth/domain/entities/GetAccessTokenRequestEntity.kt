package ru.sangel.auth.domain.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAccessTokenRequestEntity (
    @SerialName("refresh_token")
    val refreshToken: String,
)
