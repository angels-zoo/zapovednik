package ru.sangel.zaya.data.contacts.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddFavoriteRequestEntity(
    @SerialName("phone")
    val phone: String,
    @SerialName("name")
    val name: String,
    @SerialName("access_token")
    val accessToken: String,
)