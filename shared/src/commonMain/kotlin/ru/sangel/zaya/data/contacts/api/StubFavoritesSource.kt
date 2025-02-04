package ru.sangel.zaya.data.contacts.api

class StubFavoritesSource: FavoritesSource {
    override suspend fun addFavorite(phone: String, name: String, accessToken: String) {}

    override suspend fun delteFavorite(phone: String, accessToken: String) {}
}