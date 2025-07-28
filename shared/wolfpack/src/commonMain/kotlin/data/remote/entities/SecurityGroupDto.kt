@file:OptIn(ExperimentalUuidApi::class)

package data.remote.entities

import kotlinx.serialization.SerialName
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class SecurityGroupDto(
    val id: Uuid,
    @SerialName("name_id")
    val nameId: String,
    val description: String,
    @SerialName("organization_id")
    val organisationId: Uuid,
    @SerialName("created_at")
    val createdAt: String
)