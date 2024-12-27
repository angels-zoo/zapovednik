package ru.sangel.zaya.data.users

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.map.entities.LocationEntity

interface UserApi {
    @GET("api/about-user")
    suspend fun getMyUser(): HttpResponse

    @PATCH("api/location/update-coodinates")
    suspend fun updateCoordinates(
        @Body locationEntity: LocationEntity,
    ) : HttpResponse

    @POST("api/location/near-users")
    suspend fun getNearestUser(): HttpResponse
}
