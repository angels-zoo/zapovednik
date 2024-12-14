package ru.sangel.zaya.data.auth.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthPhoneResponseEntity (
    @SerialName("detail")
    val detail: String? = null
)