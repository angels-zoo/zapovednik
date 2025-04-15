package ru.sangel.zaya.data.map.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EventsDto(
    @SerialName("events_id")
    val eventsIds: List<String>
)
