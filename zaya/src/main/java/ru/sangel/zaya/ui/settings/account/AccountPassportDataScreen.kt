package ru.sangel.zaya.ui.settings.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.PassportDataComponent
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportDataField
import ru.sangel.zaya.presentation.components.main.settings.account.passport_data.entities.PassportFieldType
import ru.sangel.common.ui.theme.text.SangelTextField
import ru.sangel.zaya.R
import ru.sangel.common.ui.theme.buttons.SangelButtonWideGreen

@Composable
fun AccountPassportDataScreen(component: PassportDataComponent) {
    val state = component.model.subscribeAsState().value
    val isSaveEnabled = state.passportDataFields.all { it.isValid == PassportDataField.Validity.VALID }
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
        if (!isSaveEnabled){
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp, start=22.dp, end = 22.dp, bottom = 26.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    modifier = Modifier.size(28.dp),
                    painter = painterResource(id = R.drawable.ic_need_to_upload_data),
                    contentDescription = "",
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    modifier = Modifier.fillMaxWidth().padding(end = 16.dp),
                    text = "Заполните недостающую информацию",
                    style = SangelTheme.textStyles.forComments
                )
            }
        }
        state.passportDataFields.forEach { field ->
            SangelTextField(
                isError = field.isValid != PassportDataField.Validity.VALID,
                text = field.text,
                onTextChange = { component.onFieldChange(field.copy(text = it)) },
                placeholderText = field.placeholderText,
                keyboardOptions = field.keyboardOptions
            )
        }
        SangelButtonWideGreen(
            enabled = isSaveEnabled,
            onClick = component::onSaveAndExit,
            content = {
                Text(
                    text = stringResource(id = R.string.save),
                    style = SangelTheme.textStyles.bodyTxt,
                    color = SangelTheme.colors.majorWhite
                )
            }
        )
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
