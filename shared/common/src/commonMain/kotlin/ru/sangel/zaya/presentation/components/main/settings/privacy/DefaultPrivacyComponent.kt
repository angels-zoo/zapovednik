package ru.sangel.zaya.presentation.components.main.settings.privacy

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.first
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import kotlin.coroutines.CoroutineContext

class DefaultPrivacyComponent(
    private val usersRepository: UsersRemoteRepository,
    private val contactsRepository: ContactsRepository,
    private val appPrefs: AppPrefs,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : PrivacyComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(PrivacyComponent.Model())
    override val model: Value<PrivacyComponent.Model> = _model

    init {
        setupSwitch()
        setupFavContactsPreview()
    }

    override fun switchFavContactsSeeGeo() {
        val newValue = !_model.value.isFavContactsSeeGeo
        _model.update { it.copy(isFavContactsSeeGeo = newValue) }
        coroutineScope.launchWithExceptionHandler {
            appPrefs.setValue(AppPrefs.IS_SHOW_LOCATION_TO_SELECTED_CONTACTS, newValue)
            updateVisibilityType()
        }
    }

    override fun switchNearbyUsersSeeGeo() {
        val newValue = !_model.value.isNearbyUsersSeeGeo
        _model.update { it.copy(isNearbyUsersSeeGeo = newValue) }
        coroutineScope.launchWithExceptionHandler {
            appPrefs.setValue(AppPrefs.IS_SHOW_LOCATION_TO_NEARBY_USERS, newValue)
            updateVisibilityType()
        }
    }

    private fun setupSwitch() {
        coroutineScope.launchWithExceptionHandler {
            val isFavContactsSeeGeo =
                appPrefs.getValue(AppPrefs.IS_SHOW_LOCATION_TO_SELECTED_CONTACTS).first() == true
            val isNearbyUsersSeeGeo =
                appPrefs.getValue(AppPrefs.IS_SHOW_LOCATION_TO_NEARBY_USERS).first() == true
            _model.update {
                it.copy(
                    isFavContactsSeeGeo = isFavContactsSeeGeo,
                    isNearbyUsersSeeGeo = isNearbyUsersSeeGeo
                )
            }
            updateVisibilityType()
        }
    }

    private fun setupFavContactsPreview() {
        coroutineScope.launchWithExceptionHandler {
            val favs = contactsRepository.favorites.first()
            val contactsPreviewText = createContactsPreviewText(favs)
            _model.update { it.copy(contactsPreviewText = contactsPreviewText) }
        }
    }

    private fun updateVisibilityType() {
        val isFavContactsSeeGeo = _model.value.isFavContactsSeeGeo
        val isNearbyUsersSeeGeo = _model.value.isNearbyUsersSeeGeo

        val visibilityType = when {
            isFavContactsSeeGeo && !isNearbyUsersSeeGeo -> "Избранные контакты"
            !isFavContactsSeeGeo && !isNearbyUsersSeeGeo -> "Никто"
            isNearbyUsersSeeGeo -> {
                _model.update { it.copy(isFavContactsSeeGeo = true) }
                "Все"
            }
            else -> "Никто"
        }

        coroutineScope.launchWithExceptionHandler {
            usersRepository.setVisibilityType(visibilityType)
        }
    }

    companion object {
        const val MAX_DISPLAYED_CONTACTS = 3
        private fun createContactsPreviewText(favContacts: List<ContactUiEntity>): String {
            var outStr = ""
            favContacts.forEachIndexed { i, item ->
                if (i >= MAX_DISPLAYED_CONTACTS) return@forEachIndexed
                outStr += "${item.name} "
            }
            if (favContacts.size >= MAX_DISPLAYED_CONTACTS) {
                outStr += "и еще ${favContacts.size - MAX_DISPLAYED_CONTACTS}"
            }
            return outStr
        }
    }
}