package ru.sangel.auth.contract

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class AuthTokens(
    @SerialName("access_token")
    val accessToken: String?,
    @SerialName("refresh_token")
    val refreshToken: String?
)
