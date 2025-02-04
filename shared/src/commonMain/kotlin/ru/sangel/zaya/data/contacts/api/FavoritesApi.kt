package ru.sangel.zaya.data.contacts.api

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.POST
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.data.contacts.entities.AddFavoriteRequestEntity
import ru.sangel.zaya.data.contacts.entities.DeleteFavoriteRequestEntity

interface FavoritesApi {
    @POST("/settings/add_favourite_contact")
    suspend fun addFavorite(
        @Body addFavoriteRequestEntity: AddFavoriteRequestEntity,
    ) : HttpResponse

    @POST("/settings/del_favourite_contact")
    suspend fun deleteContact(
        @Body deleteFavoriteRequestEntity: DeleteFavoriteRequestEntity,
    ): HttpResponse
}
