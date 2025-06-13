package ru.sangel.zaya.data.map.entities

import kotlinx.serialization.Serializable

@Serializable
data class EventStatusDto(
    val latitude: Float,
    val longitude: Float,
    val status: String
)
