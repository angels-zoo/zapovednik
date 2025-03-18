package ru.sangel.components.settings

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import org.mockito.Mockito.mock
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.main.settings.account.DefaultAccountComponent
import kotlin.coroutines.CoroutineContext

class DefaultAccountComponentTest {
    private val usersRepository: UsersRemoteRepository = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultAccountComponent(
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        coroutineContext = coroutineContext,
        usersRepository = usersRepository,
    )

}