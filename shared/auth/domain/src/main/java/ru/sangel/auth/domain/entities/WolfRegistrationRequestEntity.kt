package ru.sangel.auth.domain.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WolfRegistrationRequestEntity(
    @SerialName("registration_token")
    val registrationToken: String,
    @SerialName("name")
    val name: String,
    @SerialName("surname")
    val surname: String,
    @SerialName("patronymic")
    val patronymic: String? = null,
    @SerialName("phone")
    val phone: String,
    @SerialName("organization_code")
    val organizationCode: String,
)