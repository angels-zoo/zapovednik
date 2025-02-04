package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import ru.sangel.zaya.data.entities.VisibilityType


@Serializable
data class SetVisibilityTypeRequestEntity(
    @SerialName("visibility_type")
    val visibilityType: VisibilityType,
    @SerialName("access_token")
    val accessToken: String,
)