package ru.sangel.components.login

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.data.auth.entities.AuthTokens
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.login.signUp.DefaultSignUpComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.login.signUp.entities.ModelSignUp
import ru.sangel.zaya.presentation.components.login.signUp.entities.PersonalInfo
import ru.sangel.zaya.presentation.entities.States
import ru.sangel.zaya.presentation.utils.Validator
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultSignUpComponentTest {

    private val authRepository: AuthRepository = mock()
    private val userRepo: UserLocalRepository = mock()
    private val onBack: () -> Unit = mock()
    private val toMain: () -> Unit = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultSignUpComponent(
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        coroutineContext = coroutineContext,
        authRepository = authRepository,
        phoneNumber = "",
        toMain = toMain,
        onBack = onBack,
        userRepo = userRepo,
        registrationToken = ""
    )

    @Test
    fun `WHEN changeName THEN check model`() {
        val name = "changeName test"
        val infoType = PersonalInfo.InfoType.FIRST_NAME
        val component = buildTestComponent()
        component.changePersonalInfoText(
            PersonalInfo(
                infoType = infoType,
                text = name
            )
        )
        assertEquals(name, component.model.value.firstName.text)
    }

    @Test
    fun `WHEN changePhone THEN check model`() {
        val phone = "changeName test"
        val infoType = PersonalInfo.InfoType.PHONE
        val component = buildTestComponent()
        component.changePersonalInfoText(
            PersonalInfo(
                infoType = infoType,
                text = phone
            )
        )
        assertEquals(phone, component.model.value.phone.text)
    }

    @Test
    fun `WHEN changeMail THEN check model`() {
        val name = "changeMail test"
        val infoType = PersonalInfo.InfoType.EMAIL
        val component = buildTestComponent()
        component.changePersonalInfoText(
            PersonalInfo(
                infoType = infoType,
                text = name
            )
        )

        assertEquals(name, component.model.value.email.text)
    }

    @Test
    fun `GIVEN wrong email WHEN singUp THEN check model`() = runTest {
        val email = "test wrong email"
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        component.changePersonalInfoText(
            PersonalInfo(
                infoType = PersonalInfo.InfoType.EMAIL,
                text = email
            )
        )
        component.signUp()

        advanceUntilIdle()
        assert(component.model.value.state is States.Error)
    }

    @Test
    fun `GIVEN correct email WHEN singUp THEN check model`() = runTest {
        val email = "mezhendosina@ya.ru"
        val component = buildTestComponent(StandardTestDispatcher(testScheduler))
        component.changePersonalInfoText(
            PersonalInfo(
                infoType = PersonalInfo.InfoType.EMAIL,
                text = email
            )
        )

        val mockAuthTokens = AuthTokens(
            accessToken = "access_token",
            refreshToken = "refresh_token"
        )
        `when`(
            authRepository.registration(
                email = email,
                name = "",
                surname = "",
                patronymic = null,
                phone = "",
                registrationToken = ""
            )
        ).thenReturn(Result.success(mockAuthTokens))
        `when`(userRepo.setUserName("")).thenReturn(true)
        `when`(userRepo.setUserSurname("")).thenReturn(true)


        component.signUp()
        advanceUntilIdle()

        verify(authRepository).registration("", "", "", null, "", email)
        verify(toMain).invoke()
    }

    @Test
    fun `WHEN onBack THEN invoke onBack`() {
        val component = buildTestComponent()
        component.onBack()

        verify(onBack).invoke()
    }

    @Test
    fun `test email validation function`() {
        val correctEmail1 = "email@gmail.com"
        val correctEmail2 = "email123@yandex.рф"
        val incorrectEmail1 = "`~&@yandex.123"
        val incorrectEmail2 = "мыло"

        assert(Validator.isValidEmail(correctEmail1))
        assert(Validator.isValidEmail(correctEmail2))
        assert(!Validator.isValidEmail(incorrectEmail1))
        assert(!Validator.isValidEmail(incorrectEmail2))
    }

    @Test
    fun `WHEN all fields are correct THEN canRegister`() {
        val correctLastName = PersonalInfo(infoType = PersonalInfo.InfoType.LAST_NAME, "Ivanov")
        val correctFirstName = PersonalInfo(infoType = PersonalInfo.InfoType.FIRST_NAME, "Ivanov")
        val correctMiddleName = PersonalInfo(infoType = PersonalInfo.InfoType.MIDDLE_NAME, "Ivanov")
        val correctPhone = PersonalInfo(infoType = PersonalInfo.InfoType.PHONE, "+79932191534")
        val correctEmail = PersonalInfo(infoType = PersonalInfo.InfoType.EMAIL, "email@gmail.com")

        val model = ModelSignUp(
            isPhotoLoaded = true,
            lastName = correctLastName,
            firstName = correctFirstName,
            middleName = correctMiddleName,
            phone = correctPhone,
            email = correctEmail,
            consents = Consent.ConsentType.entries.map {
                Consent(
                    consentType = it,
                    isChecked = true
                )
            }
        )

        assertEquals(true, model.canRegister)
    }
}