@file:OptIn(ExperimentalUuidApi::class)

package data.remote.source

import data.remote.entities.EditEmployeeRequest
import data.remote.entities.EmployeeRequest
import data.remote.entities.SecurityGroupDto
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface SettingsSource {
    suspend fun description(description: String)
    suspend fun getSgInfo(): SecurityGroupDto
    suspend fun addEmployee(employeeRequest: EmployeeRequest)
    suspend fun editEmployee(editEmployeeRequest: EditEmployeeRequest)
    suspend fun activateEmployee(eventId: Uuid)
    suspend fun getEmployees(): List<SecurityGroupDto>
}