package ru.sangel.components.device

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.benasher44.uuid.Uuid
import com.juul.kable.Advertisement
import com.juul.kable.Identifier
import com.juul.kable.ManufacturerData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.presentation.components.main.device.connect.DefaultConnectDeviceComponent
import ru.sangel.zaya.presentation.entities.ConnectDeviceEntity
import kotlin.coroutines.CoroutineContext
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultConnectDeviceComponentTest {

    private val deviceRepository: DeviceRepository = mock()
    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultConnectDeviceComponent(
        deviceRepository = deviceRepository,
        onConnected = {},
        coroutineContext = coroutineContext,
        componentContext = DefaultComponentContext(LifecycleRegistry())
    )

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher(TestCoroutineScheduler()))
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `Check new device added to 'available device' list correctly`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val advertisement = advertisementStub
        whenever(deviceRepository.getAvaliableDevices()).thenReturn(
            flow { emit(advertisement) }
        )
        whenever(deviceRepository.pairedDevices).thenReturn(
            flow { emit(emptyList()) }
        )
        whenever(deviceRepository.getDeviceFromDb(address = advertisementStub.identifier)).thenReturn(
            null
        )
        component.observeForDevices()
        advanceUntilIdle()
        assertEquals(
            expected = component.model.value.list,
            actual = listOf(
                ConnectDeviceEntity(
                    advertisement.identifier,
                    advertisement.name ?: "",
                )
            )
        )
    }

    companion object {
        val advertisementStub
            get() = object : Advertisement {
                override val identifier: Identifier get() = "ad Id"
                override val isConnectable: Boolean? = true
                override val manufacturerData: ManufacturerData? = null
                override val name: String? = "Device"
                override val peripheralName: String? = "Name 2"
                override val rssi: Int = 1
                override val txPower: Int? = 1
                override val uuids: List<Uuid> = listOf(Uuid.randomUUID())

                override fun manufacturerData(companyIdentifierCode: Int): ByteArray? {
                    return byteArrayOf()
                }

                override fun serviceData(uuid: Uuid): ByteArray? {
                    return null
                }
            }
    }

}