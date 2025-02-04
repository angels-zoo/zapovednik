package ru.sangel.zaya.data.contacts.api

interface FavoritesSource {
    suspend fun addFavorite(
        phone: String,
        name: String,
        accessToken: String,
    )

    suspend fun delteFavorite(
        phone: String,
        accessToken: String
    )
}
