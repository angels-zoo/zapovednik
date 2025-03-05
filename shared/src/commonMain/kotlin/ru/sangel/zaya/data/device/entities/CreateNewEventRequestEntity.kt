package ru.sangel.zaya.data.device.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateNewEventRequestEntity(
    @SerialName("start_latitude")
    val startLatitude: Float,
    @SerialName("start_longitude")
    val startLongitude: Float,
    @SerialName("called_security_group")
    val calledSecurityGroup: Boolean,
    @SerialName("called_users")
    val calledUsers: Boolean

)