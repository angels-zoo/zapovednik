@file:OptIn(ExperimentalUuidApi::class)

package data.remote

import data.remote.entities.EditEmployeeRequest
import data.remote.entities.EmployeeRequest
import data.remote.entities.SecurityGroupDto
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface SettingsApi {

    @POST("$BASE/description")
    suspend fun description(
        @Body description: String
    )

    @GET("$BASE/get_sg_info")
    suspend fun getSgInfo(): SecurityGroupDto

    @POST("$BASE/add_employee")
    suspend fun addEmployee(
        @Body employeeRequest: EmployeeRequest
    )

    @POST("$BASE/edit_employee")
    suspend fun editEmployee(
        @Body editEmployeeRequest: EditEmployeeRequest
    )

    @POST("$BASE/active_employee")
    suspend fun activateEmployee(
        @Body eventId: Uuid
    )

    @GET("$BASE/get_employees")
    suspend fun getEmployees(): List<SecurityGroupDto>

    companion object {
        private const val BASE = "settings/sg"
    }
}