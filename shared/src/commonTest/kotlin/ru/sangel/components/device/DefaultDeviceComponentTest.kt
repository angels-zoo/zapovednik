package ru.sangel.components.device

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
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
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.kotlin.whenever
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.entities.UserEntity
import ru.sangel.zaya.data.entities.UserStatus
import ru.sangel.zaya.data.entities.VisibilityType
import ru.sangel.zaya.data.users.UsersRepository
import ru.sangel.zaya.di.initModules
import ru.sangel.zaya.presentation.components.main.device.DefaultDeviceComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.DefaultContactsComponent
import ru.sangel.zaya.presentation.entities.DeviceUiEntity
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultDeviceComponentTest {

    private val deviceRepository: DeviceRepository = mock()
    private val usersRepository: UsersRepository = mock()

    private val toAddDevice: () -> Unit = mock()
    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultDeviceComponent(
        deviceRepository = deviceRepository,
        toAddDevice = toAddDevice,
        componentContext = DefaultComponentContext(LifecycleRegistry())
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher(TestCoroutineScheduler()))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    /*@Test
    fun `WHEN getUser THEN check model`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val userStub = UserEntity.stub()
        whenever(usersRepository.getMine()).thenReturn(userStub)
        component.getUser()
        advanceUntilIdle()
        assertEquals(UserEntity.stub(), component.model.value.name)
    }*/

    @Test
    fun `WHEN setBluetoothAvailability THEN check model`() {
        val component = buildTestComponent()
        val availability = false
        component.setBluetoothAvailability(availability)

        assertEquals(availability, component.model.value.bluetoothAvailable)
    }

    @Test
    fun `WHEN toAddDevice THEN invoke toAddDevice`() {
        buildTestComponent().toAddDevice()

        verify(toAddDevice).invoke()
    }


}