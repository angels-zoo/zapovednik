package data.remote.entities

import kotlinx.serialization.SerialName

data class EmployeeRequest(
    @SerialName("fullname")
    val fullName: String,
    val phone: String
)
