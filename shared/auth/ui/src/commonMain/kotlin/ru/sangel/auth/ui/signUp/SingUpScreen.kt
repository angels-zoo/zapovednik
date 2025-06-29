package ru.sangel.auth.ui.signUp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.setSingletonImageLoaderFactory
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.arkivanov.decompose.value.MutableValue
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.coil.addPlatformFileSupport
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ru.sangel.auth.ui.signUp.component.SignUpComponent
import ru.sangel.auth.ui.signUp.component.entities.ModelSignUp
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo
import ru.sangel.common.ui.theme.SangelTheme
import ru.sangel.common.ui.theme.buttons.SangelButtonWideGreen
import ru.sangel.common.ui.theme.text.SangelTextField
import sangel.shared.auth.ui.generated.resources.Res
import sangel.shared.auth.ui.generated.resources.load_photo
import sangel.shared.auth.ui.generated.resources.next

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    component: SignUpComponent,
    modifier: Modifier = Modifier,
) {
    val model by component.model.subscribeAsState()
    var photoFile by remember { mutableStateOf<PlatformFile?>(null) }

    val focusManager = LocalFocusManager.current
    val coroutineScope = rememberCoroutineScope()

    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                addPlatformFileSupport()
            }
            .build()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = component::onBack) {
                        Icon(Icons.AutoMirrored.Default.KeyboardArrowLeft, contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors().copy(containerColor = Color.Transparent),
                title = { },
            )
        },
        bottomBar = {
            SangelButtonWideGreen(
                onClick = component::signUp,
                enabled = model.canRegister,
                modifier = Modifier.padding(horizontal = 28.dp, vertical = 16.dp)
            ) {
                Text(stringResource(Res.string.next))
            }
        },
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(it)) {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(vertical = 24.dp, horizontal = 12.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .size(104.dp)
                            .fillMaxSize()
                            .clip(RoundedCornerShape(40.dp))
                            .background(
                                color = SangelTheme.colors.fillsQuaternary,
                            )

                            .clickable {
                                coroutineScope.launch {
                                    photoFile = component.requestUserImage()
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        if (photoFile == null) {
                            Image(
                                imageVector = Icons.Filled.AddCircle,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                colorFilter = ColorFilter.tint(SangelTheme.colors.fillsQuaternary)
                            )
                        } else {
                            AsyncImage(
                                model = photoFile,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize()
                                    .border(
                                        width = 2.dp,
                                        color = SangelTheme.colors.labelsSecondary,
                                        shape = RoundedCornerShape(40.dp)
                                    ),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = stringResource(Res.string.load_photo),
                        fontSize = 13.sp,
                        color = SangelTheme.colors.labelsSecondary
                    )
                }
                items(items = model.personalInfos) { field ->
                    val keyboardActions = when (field.infoType) {
                        PersonalInfo.InfoType.EMAIL -> KeyboardActions(
                            onDone = {
                                if (model.canRegister) component.signUp()
                                else focusManager.clearFocus()
                            }
                        )

                        else -> KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
                    }

                    Text(
                        field.hint(),
                        modifier = Modifier.fillMaxWidth().padding(start = 12.dp, bottom = 7.dp),
                        color = SangelTheme.colors.labelsSecondary,
                        fontSize = 13.sp
                    )

                    SangelTextField(
                        text = field.text,
                        onTextChange = { component.changePersonalInfoText(field.copy(text = it)) },
                        placeholderText = field.placeholder(),
                        isError = field.isFieldError(),
                        keyboardOptions = field.keyboardOptionForPersonalField(),
                        keyboardActions = keyboardActions,
                        errorText = field.errorText(),
                        enabled = field.infoType != PersonalInfo.InfoType.PHONE
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewSignUpScreen() {
    SangelTheme {
        SignUpScreen(PreviewSignUpComponent())
    }
}

private class PreviewSignUpComponent : SignUpComponent {
    override val model = MutableValue(ModelSignUp.init("+719238392312", PersonalInfo.InfoType.entries))
    override fun changePersonalInfoText(personalInfo: PersonalInfo) {
        TODO("Not yet implemented")
    }

    override fun signUp() {
        TODO("Not yet implemented")
    }

    override fun onBack() {
        TODO("Not yet implemented")
    }

    override suspend fun requestUserImage(): PlatformFile? {
        TODO("Not yet implemented")
    }
}

