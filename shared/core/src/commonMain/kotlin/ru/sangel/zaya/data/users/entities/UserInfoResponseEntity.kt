package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserInfoResponseEntity(
    @SerialName("user")
    val user: UserInfoEntity,
    @SerialName("is_active_event")
    val isActiveEvent: Boolean,
    @SerialName("active_observer_events")
    val activeObserverEvents: List<String>?,
)