package ru.sangel.zaya.presentation.components.main.settings.account.root

import com.arkivanov.decompose.value.Value

interface AccountRootComponent {

    val model: Value<Model>

    fun setUserImageUri(uri: String)
    fun navigateToPassportData()
    fun navigateToPaymentData()
    fun navigateToContacts()


    data class Model(
        val imageFilePath: String? = null
    )
}