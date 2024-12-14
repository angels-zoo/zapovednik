package ru.sangel.zaya.data.auth.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CheckCodeResponseEntity (
    @SerialName("error")
    val error: String,
    @SerialName("detail")
    val detail: String? = null
)