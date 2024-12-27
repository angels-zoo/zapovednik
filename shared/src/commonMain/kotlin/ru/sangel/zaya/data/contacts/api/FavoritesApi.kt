package ru.sangel.zaya.data.contacts.api

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.contacts.entities.FavoriteRequestEntity

interface FavoritesApi {
    @POST("/api/favorites/add")
    suspend fun addFavorite(
        @Body favoriteRequestEntity: FavoriteRequestEntity,
    ) : HttpResponse

    @POST("/api/favotites/delete")
    suspend fun deleteContact(
        @Body favoriteRequestEntity: FavoriteRequestEntity,
    ): HttpResponse
}
