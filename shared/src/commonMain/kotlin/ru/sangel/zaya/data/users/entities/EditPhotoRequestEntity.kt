package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EditPhotoRequestEntity(
    @SerialName("photo")
    val photo: String,
    @SerialName("access_token")
    val accessToken: String,
)