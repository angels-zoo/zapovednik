package ru.sangel.components.settings

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import org.mockito.Mockito.mock
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.main.settings.account.DefaultAccountComponent
import ru.sangel.zaya.presentation.components.main.settings.account.AccountComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultAccountComponentTest {
    private val usersRepository: UsersRemoteRepository = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultAccountComponent(
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        coroutineContext = coroutineContext,
        usersRepository = usersRepository,
    )

    @Test
    fun `WHEN change any field THEN check model`() {
        val component = buildTestComponent()

        val newValue = "Name"
        AccountComponent.SettingType.entries.forEach { settingType ->
            component.editField(
                field = settingType,
                value = newValue
            )
            assertEquals(newValue, component.model.value.settings.find { it.settingType == settingType }?.value)
        }
    }

}