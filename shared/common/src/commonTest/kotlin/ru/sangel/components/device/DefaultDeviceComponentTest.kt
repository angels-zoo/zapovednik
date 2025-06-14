package ru.sangel.components.device

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.map.repo.LocationRepository
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.main.device.DefaultDeviceComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultDeviceComponentTest {
    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())
    private val testDispatcher = StandardTestDispatcher()

    private val deviceRepository: DeviceRepository = mock()
    private val usersRepository: UsersRemoteRepository = mock()
    private val locationRepository: LocationRepository = mock()

    private val toAddDevice: () -> Unit = mock()

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultDeviceComponent(
        deviceRepository = deviceRepository,
        toAddDevice = toAddDevice,
        componentContext = componentContext,
        coroutineContext = coroutineContext,
        usersRepository = usersRepository,
        locationRepository = locationRepository,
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
    fun `WHEN getuser THEN check model`() {
        val component = buildTestComponent()
        val availability = true
        component.setBluetoothAvailability(availability)

        assertEquals(availability, component.model.value.bluetoothAvailable)
    }

    @Test
    fun `WHEN setBluetoothAvailability THEN check model`() {
        val component = buildTestComponent()
        val availability = true
        component.setBluetoothAvailability(availability)

        assertEquals(availability, component.model.value.bluetoothAvailable)
    }

    @Test
    fun `WHEN toAddDevice THEN invoke toAddDevice`() {
        buildTestComponent().toAddDevice()

        verify(toAddDevice).invoke()
    }


}