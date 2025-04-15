package ru.sangel.zaya.presentation.components.main.map

import com.arkivanov.decompose.value.Value

interface HelpVictimDialogComponent {

    val model: Value<Model>
    fun helpVictim()
    fun closeDialog()

    sealed class Model {
        object Loading: Model()
        data class Success(val victimName: String): Model()
    }
}