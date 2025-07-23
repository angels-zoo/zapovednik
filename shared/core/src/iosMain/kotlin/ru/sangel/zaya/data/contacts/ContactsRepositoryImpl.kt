package ru.sangel.zaya.data.contacts

import kotlinx.coroutines.flow.Flow
import org.koin.core.component.KoinComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity

actual class ContactsRepositoryImpl() : ContactsRepository,
    KoinComponent {
    actual override val favorites: Flow<List<ContactUiEntity>>
        get() = TODO("Not yet implemented")

    actual override suspend fun getContacts(): List<ContactUiEntity> {
        TODO("Not yet implemented")
    }

    actual override suspend fun addFavorite(
        contactUiEntity: ContactUiEntity,
        accessToken: String
    ): Result<Unit> {
        TODO("Not yet implemented")
    }

    actual override suspend fun deleteFavorite(
        contactUiEntity: ContactUiEntity,
        accessToken: String
    ): Result<Unit> {
        TODO("Not yet implemented")
    }
}
