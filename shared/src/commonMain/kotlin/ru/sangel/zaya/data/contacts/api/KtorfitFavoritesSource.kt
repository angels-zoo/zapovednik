package ru.sangel.zaya.data.contacts.api

import de.jensklingenberg.ktorfit.Ktorfit
import ru.sangel.zaya.data.BaseKtorfitSource
import ru.sangel.zaya.data.contacts.entities.AddFavoriteRequestEntity
import ru.sangel.zaya.data.contacts.entities.DeleteFavoriteRequestEntity

class KtorfitFavoritesSource(
    private val ktorfit: Ktorfit,
) : BaseKtorfitSource(),
    FavoritesSource {
    private val favoritesApi by lazy { ktorfit.createFavoritesApi() }

    override suspend fun addFavorite(
        phone: String,
        name: String,
        accessToken: String
    ) =
        wrapKtorfitExceptions {
            favoritesApi.addFavorite(AddFavoriteRequestEntity(phone, name, accessToken))
        } as Unit

    override suspend fun delteFavorite(phone: String, accessToken: String) =
        wrapKtorfitExceptions {
            favoritesApi.deleteContact(DeleteFavoriteRequestEntity(phone, accessToken))
        } as Unit
}
