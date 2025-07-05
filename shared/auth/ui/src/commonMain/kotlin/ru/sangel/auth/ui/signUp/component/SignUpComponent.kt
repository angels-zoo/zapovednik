package ru.sangel.auth.ui.signUp.component

import com.arkivanov.decompose.value.Value
import io.github.vinceglb.filekit.PlatformFile
import ru.sangel.auth.ui.signUp.component.entities.ModelSignUp
import ru.sangel.auth.ui.signUp.component.entities.PersonalInfo

interface SignUpComponent {

    val model: Value<ModelSignUp>

    fun changePersonalInfoText(personalInfo: PersonalInfo)

    fun signUp()

    fun onBack()

    suspend fun requestUserImage(): PlatformFile?
}
