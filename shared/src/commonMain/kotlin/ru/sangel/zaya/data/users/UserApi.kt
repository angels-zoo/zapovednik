package ru.sangel.zaya.data.users

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.map.entities.LocationEntity
import ru.sangel.zaya.data.users.entities.EditAccountRequestEntity
import ru.sangel.zaya.data.users.entities.EditPhotoRequestEntity
import ru.sangel.zaya.data.users.entities.PassportRequestEntity
import ru.sangel.zaya.data.users.entities.SetVisibilityTypeRequestEntity

interface UserApi {
    @GET("api/about-user")
    suspend fun getMyUser(): HttpResponse

    @PATCH("api/location/update-coodinates")
    suspend fun updateCoordinates(
        @Body locationEntity: LocationEntity,
    ) : HttpResponse

    @POST("api/location/near-users")
    suspend fun getNearestUser(): HttpResponse

    @POST("/settings/edit_account")
    suspend fun editAccount(
        @Body editAccountRequestEntity: EditAccountRequestEntity,
    ) : HttpResponse

    @POST("/settings/edit_photo")
    suspend fun editPhoto(
        @Body editPhotoRequestEntity: EditPhotoRequestEntity,
    ): HttpResponse

    @POST("/settings/set_visibility_type")
    suspend fun setVisibilityType(
        @Body setVisibilityTypeRequestEntity: SetVisibilityTypeRequestEntity,
    ): HttpResponse

    @POST("/settings/passport")
    suspend fun editPassport(
        @Body passportRequestEntity: PassportRequestEntity,
    ): HttpResponse

    @GET("/settings/get_passport")
    suspend fun getPassport(): HttpResponse
}
