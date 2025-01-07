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
        toCheckCode = {}
    )

    @Test
    fun `WHEN enter valid russian phone number THEN can navigate to next screen`() {
        val component = buildTestComponent()

        val validNum1 = "9932191514"
        val validNum2 = "9932191514"
        val validNum3 = "993 219 15 14"
        val invalidNum2 = "+7 adb adf ad jk"
        val invalidNum3 = ""

        val validNumbers = listOf(validNum1, validNum2, validNum3)
        validNumbers.forEach {
            component.onPhoneFieldChange(it)
            assertEquals(true, component.model.value.canNavigateToNextScreen)
        }

        val invalidNumbers = listOf(invalidNum2, invalidNum3)
        invalidNumbers.forEach {
            component.onPhoneFieldChange(it)
            assertEquals(false, component.model.value.canNavigateToNextScreen)
        }
    }
}