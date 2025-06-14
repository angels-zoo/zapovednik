package ru.sangel.auth.domain.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UploadPhotoResponseEntity (
    @SerialName("photo_id")
    val photoId: String,
)
