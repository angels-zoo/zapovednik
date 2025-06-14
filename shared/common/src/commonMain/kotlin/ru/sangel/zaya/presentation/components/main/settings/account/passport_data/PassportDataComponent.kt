package ru.sangel.zaya.presentation.components.main.settings.account.passport_data

import com.arkivanov.decompose.value.Value
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportDataField
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportFieldType

interface PassportDataComponent {

    val model: Value<Model>

    fun onBackClick()
    fun onSaveAndExit()
    fun onExitUnsaved()
    fun onFieldChange(field: PassportDataField)

    data class Model(
        val passportDataFields: List<PassportDataField> = emptyFields(),
        val isExitDialogOpen : Boolean = false
    ) {
        companion object {
            private fun emptyFields() = PassportFieldType.entries.map {
                when(it){
                    PassportFieldType.BLOCK_NUM,
                    PassportFieldType.SECOND_NAME -> PassportDataField(fieldType = it, isValid = PassportDataField.Validity.VALID)
                    else -> PassportDataField(fieldType = it, isValid = PassportDataField.Validity.EMPTY)
                }
            }
        }
    }
}