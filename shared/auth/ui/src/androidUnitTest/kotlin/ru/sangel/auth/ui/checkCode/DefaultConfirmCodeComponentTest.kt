package ru.sangel.auth.ui.checkCode

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import ru.sangel.auth.contract.AuthRepository
import ru.sangel.auth.ui.checkCode.component.DefaultConfirmCodeComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultConfirmCodeComponentTest {
    private val authRepository: AuthRepository = mock()
    private val enterCode: () -> Unit = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultConfirmCodeComponent(
        authRepository = authRepository,
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        phoneNumber = "",
        coroutineContext = coroutineContext,
        backToSignIn = {},
        onCodeCorrectAndUserNotSignedUp = {_, _ ->},
        onCodeCorrectAndUserSignedUp = {}
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher(TestCoroutineScheduler()))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `WHEN onCodeChanges THEN check model`() {
        val component = buildTestComponent()
        val newCode = "1234567"

        component.onCodeChanges(newCode)

        assertEquals(newCode, component.model.value.code)
    }

    @Test
    fun `WHEN enter THEN authRepository otp is called with current code`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val code = "123456"

        component.onCodeChanges(code)
        component.enter()
        advanceUntilIdle()

        verify(authRepository).checkCode("", code)
    }
}
