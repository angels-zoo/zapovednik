package ru.sangel.components.login.onboarding

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import ru.sangel.zaya.presentation.components.login.checkCode.DefaultConfirmCodeComponent
import ru.sangel.zaya.presentation.components.login.onboarding.DefaultOnboardingComponent
import kotlin.test.Test

class DefaultOnboardingComponentTest {
    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())
    private val testDispatcher = StandardTestDispatcher()
    private val toSignIn: () -> Unit = mock()
    private val onboardingComponent = DefaultOnboardingComponent(
        componentContext = componentContext,
        toSignIn
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `WHEN toSignIn THEN invoke toSignIn`() {
        onboardingComponent.toSignIn()
        verify(toSignIn).invoke()

    }

}