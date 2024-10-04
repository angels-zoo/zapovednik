package ru.sangel.components.settings

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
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
import org.mockito.kotlin.whenever
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.device.DeviceRepository
import ru.sangel.zaya.data.users.UsersRepository
import ru.sangel.zaya.presentation.components.main.device.DefaultDeviceComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import ru.sangel.zaya.presentation.components.main.settings.contacts.DefaultContactsComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultContactsComponentTest {
    private val contactsRepository: ContactsRepository = mock()

    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultContactsComponent(
        componentContext = componentContext,
        contactsRepository = contactsRepository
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
    fun `WHEN editQuery THEN check model`() {
        val component = buildTestComponent()
        val query = "newQuery test"
        component.editQuery(query)
        assertEquals(query, component.model.value.query)
    }

    @Test
    fun `WHEN addContact THEN check model`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val contact = ContactUiEntity(
            id = 1,
            name = "Имя",
            phoneNumber = "phone",
            favorite = false,
        )
        component.addContact(contact)
        verify(contactsRepository).addFavorite(contact)
    }

    @Test
    fun `WHEN deleteContact THEN check model`() = runTest{
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val contact = ContactUiEntity(
            id = 1,
            name = "Имя",
            phoneNumber = "phone",
            favorite = false,
        )
        component.deleteContact(contact)
        verify(contactsRepository).deleteFavorite(contact)
    }

}