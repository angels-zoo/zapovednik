package ru.sangel.components.login.signIn

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import org.mockito.kotlin.mock
import ru.sangel.zaya.presentation.components.login.signIn.DefaultSignInComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultSignInComponentTest {

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultSignInComponent(
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        coroutineContext = coroutineContext,
        authRepository = mock(),
        firebaseRepository = mock(),
        toCheckCode = {},
        toSignUp = {}
    )

    @Test
    fun `WHEN enter valid russian phone number THEN can navigate to next screen`() {
        val component = buildTestComponent()

        val validNum1 = "+79932191514"
        val validNum2 = "89932191514"
        val validNum3 = "8 993 219 15 14"
        val invalidNum1 = "8 993 219 15 12 34234"
        val invalidNum2 = "+7 adb adf ad jk"
        val invalidNum3 = ""

        val validNumbers = listOf(validNum1, validNum2, validNum3)
        validNumbers.forEach {
            component.onPhoneFieldChange(it)
            assertEquals(component.model.value.canNavigateToNextScreen, true)
        }

        val invalidNumbers = listOf(invalidNum1, invalidNum2, invalidNum3)
        invalidNumbers.forEach {
            component.onPhoneFieldChange(it)
            assertEquals(component.model.value.canNavigateToNextScreen, false)
        }
    }
}