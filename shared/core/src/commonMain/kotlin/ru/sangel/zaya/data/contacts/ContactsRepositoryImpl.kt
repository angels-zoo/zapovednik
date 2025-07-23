package ru.sangel.zaya.data.contacts

import kotlinx.coroutines.flow.Flow
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity

expect class ContactsRepositoryImpl : ContactsRepository {
    override val favorites: Flow<List<ContactUiEntity>>
    override suspend fun getContacts(): List<ContactUiEntity>
    override suspend fun addFavorite(
        contactUiEntity: ContactUiEntity,
        accessToken: String
    ): Result<Unit>

    override suspend fun deleteFavorite(
        contactUiEntity: ContactUiEntity,
        accessToken: String
    ): Result<Unit>
}
