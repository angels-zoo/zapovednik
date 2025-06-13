package ru.sangel.zaya.data.contacts.api

class StubFavoritesSource: FavoritesSource {
    override suspend fun addFavorite(phone: String, name: String) {}

    override suspend fun delteFavorite(phone: String) {}
}