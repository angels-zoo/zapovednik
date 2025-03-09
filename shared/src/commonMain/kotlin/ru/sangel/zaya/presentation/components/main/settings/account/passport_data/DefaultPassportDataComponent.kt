package ru.sangel.zaya.presentation.components.main.settings.account.passport_data

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportDataField
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportFieldType
import kotlin.coroutines.CoroutineContext

class DefaultPassportDataComponent(
    private val onExit: () -> Unit,
    private val usersRepository: UsersRemoteRepository,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : PassportDataComponent, KoinComponent, BaseComponent(componentContext, coroutineContext) {

    private val _model = MutableValue(PassportDataComponent.Model())
    override val model: Value<PassportDataComponent.Model> = _model

    init {
        coroutineScope.launch {
            // todo() - get from usersRepo
        }
    }

    override fun onBackClick() {
        _model.update { it.copy(isExitDialogOpen = true) }
    }

    override fun onSaveAndExit() {
        coroutineScope.launch {
            usersRepository.editAccount(
                name = _model.value.passportDataFields.find { it.fieldType == PassportFieldType.NAME }?.text,
                surname = _model.value.passportDataFields.find { it.fieldType == PassportFieldType.SURNAME }?.text,
                patronymic = _model.value.passportDataFields.find { it.fieldType == PassportFieldType.SECOND_NAME }?.text
            )
            onExit()
        }
    }

    override fun onExitUnsaved() = onExit()

    override fun onFieldChange(field: PassportDataField) {
        _model.update { state ->
            state.copy(
                passportDataFields = state.passportDataFields.map {
                    if (it.fieldType == field.fieldType) field else it
                }
            )
        }
    }

}