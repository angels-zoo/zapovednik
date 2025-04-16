package ru.sangel.zaya.data.map.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EventStatusRequestDto(
    @SerialName("event_id")
    val eventId: String
)
