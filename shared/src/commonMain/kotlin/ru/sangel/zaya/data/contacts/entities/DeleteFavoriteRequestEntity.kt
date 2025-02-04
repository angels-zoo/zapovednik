package ru.sangel.zaya.data.contacts.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DeleteFavoriteRequestEntity(
    @SerialName("phone")
    val phone: String,
    @SerialName("access_token")
    val accessToken: String,
)