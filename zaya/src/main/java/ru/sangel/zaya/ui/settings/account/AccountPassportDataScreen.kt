package ru.sangel.zaya.ui.settings.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.PassportDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportDataField
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportFieldType
import ru.sangel.zaya.ui.components.SangelTextField
import ru.sangel.zaya.R

@Composable
fun AccountPassportDataScreen(component: PassportDataComponent) {
    val state = component.model.subscribeAsState().value
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
        ),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(22.dp)
    ) {
        state.passportDataFields.forEach { field ->
            SangelTextField(
                text = field.text,
                onTextChange = { component.onFieldChange(field.copy(text = it)) },
                placeholderText = field.placeholderText,
                keyboardOptions = field.keyboardOptions
            )
        }
    }
}

private val PassportDataField.placeholderText: String
    @Composable get() = when (this.fieldType) {
        PassportFieldType.SURNAME -> stringResource(R.string.passport_field_surname_placeholder_text)
        PassportFieldType.NAME -> stringResource(R.string.passport_field_name_placeholder_text)
        PassportFieldType.SECOND_NAME -> stringResource(R.string.passport_field_second_name_placeholder_text)
        PassportFieldType.PASSPORT_SERIES -> stringResource(R.string.passport_field_passport_series_placeholder_text)
        PassportFieldType.PASSPORT_NUMBER -> stringResource(R.string.passport_field_passport_number_placeholder_text)
        PassportFieldType.PASSPORT_AGENCY -> stringResource(R.string.passport_field_passport_agency_placeholder_text)
        PassportFieldType.PASSPORT_CODE -> stringResource(R.string.passport_field_passport_code_placeholder_text)
        PassportFieldType.REGISTRATION_ADDRESS -> stringResource(R.string.passport_field_registration_address_placeholder_text)
        PassportFieldType.HOUSE_NUM -> stringResource(R.string.passport_field_house_num_placeholder_text)
        PassportFieldType.BLOCK_NUM -> stringResource(R.string.passport_field_block_num_placeholder_text)
        PassportFieldType.ROOM_NUM -> stringResource(R.string.passport_field_room_num_placeholder_text)
    }

private val PassportDataField.keyboardOptions: KeyboardOptions
    @Composable get() = when (this.fieldType) {
        PassportFieldType.SURNAME -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.NAME -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.SECOND_NAME -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.PASSPORT_SERIES -> KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        )

        PassportFieldType.PASSPORT_NUMBER -> KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        )

        PassportFieldType.PASSPORT_AGENCY -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.PASSPORT_CODE -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.REGISTRATION_ADDRESS -> KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Next
        )

        PassportFieldType.HOUSE_NUM -> KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        )

        PassportFieldType.BLOCK_NUM -> KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        )

        PassportFieldType.ROOM_NUM -> KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        )
    }