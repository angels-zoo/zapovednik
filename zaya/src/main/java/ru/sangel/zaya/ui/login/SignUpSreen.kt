package ru.sangel.zaya.ui.login

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.zaya.R
import ru.sangel.zaya.presentation.components.login.signUp.SignUpComponent
import ru.sangel.zaya.ui.components.PhotoPlaceholder
import ru.sangel.zaya.ui.components.SangelButtonWideGreen
import ru.sangel.zaya.ui.components.SangelTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    component: SignUpComponent,
    paddingValues: PaddingValues = PaddingValues(0.dp)
) {
    val model by component.model.subscribeAsState()

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(26.dp),
        contentPadding = paddingValues,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 46.dp)
            .imePadding()
    ) {
        item {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                ),
                title = {
                    Text(
                        text = stringResource(R.string.sign_up),
                        style = SangelTheme.textStyles.header
                    )
                },
                navigationIcon = {
                    IconButton(onClick = component::onBack) {
                        Image(
                            Icons.AutoMirrored.Default.KeyboardArrowLeft,
                            stringResource(id = R.string.back),
                        )
                    }
                }
            )
        }
        item {
            PhotoPlaceholder(
                saveBitmap = { bitmap -> component.changePhoto(bitmap)}
            )
        }
        item {
            SangelTextField(
                text = model.secondName,
                onTextChange = component::changeFirstName,
                placeholderText = stringResource(R.string.second_name)
            )
        }
        item {
            SangelTextField(
                text = model.firstName,
                onTextChange = component::changeFirstName,
                placeholderText = stringResource(R.string.first_name),
            )
        }
        item {
            SangelTextField(
                text = model.middleName,
                onTextChange = component::changeFirstName,
                placeholderText = stringResource(R.string.middle_name),
            )
        }
        item {
            SangelTextField(
                text = model.phoneNumber,
                onTextChange = component::changePhone,
                placeholderText = stringResource(R.string.phone),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )
        }
        item {
            SangelTextField(
                text = model.email,
                onTextChange = component::changeMail,
                placeholderText = stringResource(R.string.e_mail),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )
        }
        items(
            items = model.consents
        ) { consent ->
            ConsentCheckBox(
                isChecked = consent.isChecked,
                onClick = {
                    component.onConsentBoxClick(consent)
                }
            )
        }
        item {
            SangelButtonWideGreen(
                onClick = component::singUp,
                modifier = Modifier.navigationBarsPadding(),
                enabled = model.canRegister
            ) {
                Text(stringResource(R.string.register))
            }
        }
        item {
            Spacer(
                Modifier.windowInsetsBottomHeight(
                    WindowInsets.systemBars
                )
            )
        }
    }
}

@Composable
fun ConsentCheckBox(
    isChecked: Boolean,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium
    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(shape)
            .border(2.dp, SangelTheme.colors.minorGrey, shape)
            .clickable(onClick = onClick)
    ) {
        if (isChecked) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(SangelTheme.colors.majorGreen)
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Consent"
                )
            }
        }
    }
}

@Preview(device = "id:pixel_8")
@Preview(device = "id:Nexus One", showSystemUi = true)
@Preview(device = "id:Galaxy Nexus")
@Preview(device = "id:Nexus 4")
@Preview(device = "id:pixel_3a")
@Preview(device = "id:pixel_fold")
@Composable
private fun PreviewSignUpScreen() {
    SangelTheme {
        SignUpScreen(
            object : SignUpComponent {
                override val model: Value<SignUpComponent.Model>
                    get() = MutableValue(SignUpComponent.Model.init())

                override fun changeFirstName(name: String) {
                    TODO("Not yet implemented")
                }

                override fun changePhone(phone: String) {
                    TODO("Not yet implemented")
                }

                override fun changeMail(mail: String) {
                    TODO("Not yet implemented")
                }

                override fun changePassword(password: String) {
                    TODO("Not yet implemented")
                }

                override fun changePhoto(bitmap: Bitmap) {
                    TODO("Not yet implemented")
                }

                override fun singUp() {
                    TODO("Not yet implemented")
                }

                override fun onBack() {
                    TODO("Not yet implemented")
                }

                override fun onConsentBoxClick(consent: SignUpComponent.Consent) {}
            },
        )
    }
}

@Preview
@Composable
private fun CheckBoxPreview() {
    SangelTheme {
        Surface {
            ConsentCheckBox(isChecked = false, onClick = {})
            ConsentCheckBox(isChecked = true, onClick = {})
        }
    }
}
