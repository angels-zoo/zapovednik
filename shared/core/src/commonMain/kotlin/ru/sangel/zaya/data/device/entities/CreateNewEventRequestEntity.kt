package ru.sangel.zaya.data.device.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateNewEventRequestEntity(
    @SerialName("start_latitude")
    val startLatitude: Double,
    @SerialName("start_longitude")
    val startLongitude: Double,
    @SerialName("called_security_group")
    val calledSecurityGroup: Boolean,
    @SerialName("called_users")
    val calledUsers: Boolean,
)