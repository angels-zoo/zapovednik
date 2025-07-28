@file:OptIn(ExperimentalUuidApi::class)

package data.remote.source

import data.remote.SettingsApi
import data.remote.entities.EditEmployeeRequest
import data.remote.entities.EmployeeRequest
import data.remote.entities.SecurityGroupDto
import ru.sangel.zaya.data.BaseKtorfitSource
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class SettingsSourceImpl(
    private val settingsApi: SettingsApi
) : SettingsSource, BaseKtorfitSource() {

    override suspend fun description(description: String) {
        wrapKtorfitExceptionsExplicit { settingsApi.description(description) }
    }

    override suspend fun getSgInfo(): SecurityGroupDto {
        return wrapKtorfitExceptionsExplicit { settingsApi.getSgInfo() }
    }

    override suspend fun addEmployee(employeeRequest: EmployeeRequest) {
        wrapKtorfitExceptionsExplicit { settingsApi.addEmployee(employeeRequest) }
    }

    override suspend fun editEmployee(editEmployeeRequest: EditEmployeeRequest) {
        wrapKtorfitExceptionsExplicit { settingsApi.editEmployee(editEmployeeRequest) }
    }

    override suspend fun activateEmployee(eventId: Uuid) {
        wrapKtorfitExceptionsExplicit { settingsApi.activateEmployee(eventId) }
    }

    override suspend fun getEmployees(): List<SecurityGroupDto> {
        return wrapKtorfitExceptionsExplicit { settingsApi.getEmployees() }
    }
}