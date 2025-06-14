package ru.sangel.zaya.presentation.components.main.settings.privacy

import com.arkivanov.decompose.value.Value

interface PrivacyComponent {
    val model: Value<Model>

    fun switchFavContactsSeeGeo()
    fun switchNearbyUsersSeeGeo()

    data class Model(
        val isFavContactsSeeGeo: Boolean = false,
        val isNearbyUsersSeeGeo: Boolean = false,
        val contactsPreviewText: String = ""
    )
}
