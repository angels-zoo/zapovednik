package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SetVisibilityTypeRequestEntity(
    @SerialName("visibility_type")
    val visibilityType: String,
)