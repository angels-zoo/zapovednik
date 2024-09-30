package ru.sangel.zaya.presentation.components.main.settings.privacy

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.sangel.zaya.ShowLocationTo
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.coroutineContext

class DefaultPrivacyComponent(
    private val contactsRepository: ContactsRepository,
    private val appPrefs: AppPrefs,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : PrivacyComponent, BaseComponent(componentContext, coroutineContext) {
    private val _model =
        MutableValue(
            PrivacyComponent.Model(ShowLocationTo.FAVORITES, ""),
        )

    override val model: Value<PrivacyComponent.Model> = _model

    init {
        getContactsPreview()
    }

    override fun changeShowLocationTo(value: ShowLocationTo) {
        _model.update {
            PrivacyComponent.Model(
                value,
                it.contactsPreview,
            )
        }
        coroutineScope.launchWithExceptionHandler {
            appPrefs.setValue(AppPrefs.SHOW_LOCATION_TO, value.name)
        }
    }

    private fun getContactsPreview() {
        coroutineScope.launchWithExceptionHandler {
            val favs = contactsRepository.favorites.first()
            var outStr = ""

            favs.forEachIndexed { i, item ->
                if (i > 2) {
                    return@forEachIndexed
                }
                outStr += "${item.name} "
            }
            if (favs.size >= 3) {
                outStr += "и еще ${favs.size - 3}"
            }
            val showLocationTo =
                appPrefs.getValue(AppPrefs.SHOW_LOCATION_TO, ShowLocationTo.FAVORITES.name).first() ?: ShowLocationTo.FAVORITES.name

            withContext(Dispatchers.Main) {
                _model.update {
                    PrivacyComponent.Model(ShowLocationTo.valueOf(showLocationTo), outStr)
                }
            }
        }
    }

    override fun onException(error: String?) {
        TODO()
    }
}
