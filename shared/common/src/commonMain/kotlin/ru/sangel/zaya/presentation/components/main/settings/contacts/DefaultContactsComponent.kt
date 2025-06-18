package ru.sangel.zaya.presentation.components.main.settings.contacts

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import ru.sangel.zaya.TokenNotFoundException
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultContactsComponent(
    private val componentContext: ComponentContext,
    private val contactsRepository: ContactsRepository,
    private val appPrefs: AppPrefs,
    coroutineContext: CoroutineContext = Dispatchers.IO,
) : ContactsComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(ContactsComponent.Model())
    override val model: Value<ContactsComponent.Model> = _model

    override fun initContacts() {
        coroutineScope.launchWithExceptionHandler {
            val allContacts = contactsRepository.getContacts()

            withContext(Dispatchers.Main) {
                _model.update {
                    ContactsComponent.Model(
                        it.query,
                        it.favContacts,
                        allContacts,
                    )
                }
            }
            contactsRepository.favorites.collect { contacts ->
                val filteredContacts =
                    allContacts.filter { !contacts.contains(it) }.sortedBy { it.name }
                val sortedFavs = contacts.sortedBy { it.name }
                withContext(Dispatchers.Main) {
                    _model.update {
                        ContactsComponent.Model(
                            it.query,
                            sortedFavs,
                            filteredContacts,
                        )
                    }
                }
            }
        }
    }

    override fun editQuery(query: String) {
        _model.update {
            ContactsComponent.Model(
                query = query,
                favContacts = it.favContacts,
                contacts = it.contacts,
            )
        }
    }

    override fun addContact(contact: ContactUiEntity) {
        coroutineScope.launchWithExceptionHandler {
            val accessToken = appPrefs.getValue(AppPrefs.ACCESS_TOKEN, null).first()
                ?: throw TokenNotFoundException()
            val cleanedContact = contact.copy(
                phoneNumber = contact.phoneNumber.cleanPhoneNumber()
            )
            contactsRepository.addFavorite(cleanedContact, accessToken)
        }
    }

    override fun deleteContact(contact: ContactUiEntity) {
        coroutineScope.launchWithExceptionHandler {
            val accessToken = appPrefs.getValue(AppPrefs.ACCESS_TOKEN, null).first()
                ?: throw TokenNotFoundException()
            val cleanedContact = contact.copy(
                phoneNumber = contact.phoneNumber.cleanPhoneNumber()
            )
            contactsRepository.deleteFavorite(cleanedContact, accessToken)
        }
    }

    override fun sendContactsList() {
        TODO("Not yet implemented")
    }

    private fun String.cleanPhoneNumber() = Regex(NOT_NUMBERS_PATTERN)
        .replace(this, "").trim()

    companion object {
        private const val NOT_NUMBERS_PATTERN = "[^0-9+]"
    }
}
