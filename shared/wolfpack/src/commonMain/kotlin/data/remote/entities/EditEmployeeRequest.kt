@file:OptIn(ExperimentalUuidApi::class)

package data.remote.entities

import kotlinx.serialization.SerialName
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class EditEmployeeRequest(
    val id: Uuid,
    @SerialName("fullname")
    val fullName: String,
    val phone: String
) {
    constructor(
        id: Uuid
    ) : this(id = id, fullName = "", phone = "")
}
