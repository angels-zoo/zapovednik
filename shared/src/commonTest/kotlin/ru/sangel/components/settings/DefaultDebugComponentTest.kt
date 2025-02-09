package ru.sangel.components.settings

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
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.kotlin.whenever
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.messages.MessagesRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.users.UsersRepository
import ru.sangel.zaya.presentation.components.main.device.DefaultDeviceComponent
import ru.sangel.zaya.presentation.components.main.settings.debug.DebugComponent
import ru.sangel.zaya.presentation.components.main.settings.debug.DefaultDebugComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.assertEquals
import com.arkivanov.essenty.lifecycle.Lifecycle


@OptIn(ExperimentalCoroutinesApi::class)
class DefaultDebugComponentTest {

    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())
    private val appPrefs: AppPrefs = mock()
    private val messagesRepository: MessagesRepository = mock()
    private val testDispatcher = StandardTestDispatcher()
    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultDebugComponent(
        componentContext,
        messagesRepository,
        appPrefs,
        coroutineContext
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
    fun `WHEN observeNumbers is called THEN model is updated with phone numbers`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val num1 = "1234567890"
        val num2 = "0987654321"
        val numberFlow = flow { emit(num1) }
        val incomNumberFlow = flow { emit(num2) }
        whenever(appPrefs.getValue(AppPrefs.EMERGENCY_PHONE_NUMBER)).thenReturn(numberFlow)
        whenever(appPrefs.getValue(AppPrefs.EMERGENCY_INCOMING_PHONE_NUMBER)).thenReturn(incomNumberFlow)

        component.observeNumbers()
        advanceUntilIdle()

        assertEquals(num1, component.model.value.phoneNubmer)
        assertEquals(num2, component.model.value.incomingPhoneNumber)
    }

    @Test
    fun `WHEN smsTofavorites THEN check model`() = runTest{
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        component.smsTofavorites()
        advanceUntilIdle()

        verify(messagesRepository).sendMessageToFavorites()
    }

    @Test
    fun `WHEN smsTo112 THEN check model`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        component.smsTo112()
        advanceUntilIdle()
        verify(messagesRepository).sendMessageToPolice(true)
    }

    @Test
    fun `WHEN notificationToNear THEN check model`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        component.notificationToNear()
        advanceUntilIdle()
        verify(messagesRepository).sendMessagesToNearUsers()
    }
    @Test
    fun `WHEN updateNumber THEN check model`() {
        val component = buildTestComponent()
        val name = "updateNumber test"
        component.updateNumber(name)

        assertEquals(name, component.model.value.phoneNubmer)
    }
    @Test
    fun `WHEN updateIncomingNumber THEN check model`() {
        val component = buildTestComponent()
        val name = "updateIncomingNumber test"
        component.updateIncomingNumber(name)

        assertEquals(name, component.model.value.incomingPhoneNumber)
    }
    @Test
    fun `WHEN saveNumber THEN check model`() = runTest{
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val phoneNumber = "1234567890"

        component.updateNumber(phoneNumber)
        component.saveNumber()
        advanceUntilIdle()

        verify(appPrefs).setValue(AppPrefs.EMERGENCY_PHONE_NUMBER, phoneNumber)
    }
    @Test
    fun `WHEN saveIncomingNumber THEN check model`() = runTest{
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)

        val incomingPhone = "88888888888"

        component.updateIncomingNumber(incomingPhone)
        component.saveIncomingNumber()
        advanceUntilIdle()

        verify(appPrefs).setValue(AppPrefs.EMERGENCY_INCOMING_PHONE_NUMBER, incomingPhone)
    }
   @Test
   fun `WHEN changeUpdatingNumbers THEN check model`() = runTest{
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)

        val booleanValue = true
        component.changeUpdatingNumbers(booleanValue)
        advanceUntilIdle()

        verify(appPrefs).setValue(AppPrefs.FETCH_EMERGENCY_NUMBERS, booleanValue)
    }
}
