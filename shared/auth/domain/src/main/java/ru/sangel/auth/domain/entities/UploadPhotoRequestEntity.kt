package ru.sangel.auth.domain.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UploadPhotoRequestEntity (
    @SerialName("image")
    val image: String,
)
