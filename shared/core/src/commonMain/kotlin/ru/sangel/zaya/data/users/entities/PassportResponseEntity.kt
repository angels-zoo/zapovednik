package ru.sangel.zaya.data.users.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class PassportResponseEntity (
    @SerialName("passport")
    val passport: PassportRequestEntity,
)