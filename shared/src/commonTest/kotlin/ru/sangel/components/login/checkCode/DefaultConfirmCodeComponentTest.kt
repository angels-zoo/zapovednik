package ru.sangel.components.login.checkCode

import android.content.IntentFilter.AuthorityEntry
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runBlockingTest
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.mockito.Mockito.doNothing
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.kotlin.whenever
import ru.sangel.zaya.data.auth.AuthRepository
import ru.sangel.zaya.presentation.components.login.checkCode.DefaultConfirmCodeComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.DefaultContactsComponent
import ru.sangel.zaya.presentation.entities.States
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DefaultConfirmCodeComponentTest {
    private val authRepository: AuthRepository = mock()
    private val toMain: () -> Unit = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultConfirmCodeComponent(
        authRepository = authRepository,
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        toMain = toMain,
        coroutineContext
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
    fun `WHEN toMain THEN authRepository otp is called with current code`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val code = "123456"
        val phone = "79999999999"

        component.onCodeChanges(code)
        component.toMain()
        advanceUntilIdle()

        verify(authRepository).checkCode(phone, code)
        verify(toMain).invoke()
    }
}