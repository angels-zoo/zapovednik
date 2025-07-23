package ru.sangel.zaya.presentation.components.main.settings.account.passport_data

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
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
            val result = usersRepository.getPassport()
            result.fold(
                onSuccess = { passportEntity ->
                    _model.update {
                        val updatedFields = it.passportDataFields.map { field ->
                            val updatedField = when (field.fieldType) {
                                PassportFieldType.SURNAME -> field.copy(text = passportEntity.surname ?: "")
                                PassportFieldType.NAME -> field.copy(text = passportEntity.name ?: "")
                                PassportFieldType.SECOND_NAME -> field.copy(text = passportEntity.patronymic ?: "")
                                PassportFieldType.PASSPORT_SERIES -> field.copy(text = passportEntity.passportSeries ?: "")
                                PassportFieldType.PASSPORT_NUMBER -> field.copy(text = passportEntity.passportNumber ?: "")
                                PassportFieldType.PASSPORT_AGENCY -> field.copy(text = passportEntity.passportAgency ?: "")
                                PassportFieldType.PASSPORT_CODE -> field.copy(text = passportEntity.passportCode ?: "")
                                PassportFieldType.REGISTRATION_ADDRESS -> field.copy(text = passportEntity.passportAddress ?: "")
                                else -> field
                            }
                            updatedField.copy(isValid = updatedField.validityStatus)
                        }
                        it.copy(passportDataFields = updatedFields)
                    }
                },
                onFailure = {}
            )
        }
    }

    override fun onBackClick() {
        _model.update { it.copy(isExitDialogOpen = true) }
    }

    override fun onSaveAndExit() {
        coroutineScope.launch {
            with (_model.value.passportDataFields) {
                val name = find { it.fieldType == PassportFieldType.NAME }?.text
                val surname = find { it.fieldType == PassportFieldType.SURNAME }?.text
                val patronymic = find { it.fieldType == PassportFieldType.SECOND_NAME }?.text
                val passportSeries = find { it.fieldType == PassportFieldType.PASSPORT_SERIES }?.text
                val passportNumber = find { it.fieldType == PassportFieldType.PASSPORT_NUMBER }?.text
                val passportAgency = find { it.fieldType == PassportFieldType.PASSPORT_AGENCY }?.text
                val passportCode = find { it.fieldType == PassportFieldType.PASSPORT_CODE }?.text
                val passportAddress = find { it.fieldType == PassportFieldType.REGISTRATION_ADDRESS }?.text

                val updatedPatronymic = if (patronymic.isNullOrBlank()) null else patronymic

                usersRepository.editAccount(name, surname, updatedPatronymic)

                usersRepository.editPassport(
                    name,
                    surname,
                    updatedPatronymic,
                    passportSeries,
                    passportNumber,
                    passportAgency,
                    passportCode,
                    passportAddress
                )
            }
            onExit()
        }
    }

    override fun onExitUnsaved() = onExit()

    override fun onFieldChange(field: PassportDataField) {
        val field = field.copy(isValid = field.validityStatus)
        _model.update { state ->
            state.copy(
                passportDataFields = state.passportDataFields.map {
                    if (it.fieldType == field.fieldType) field else it
                }
            )
        }
    }

}