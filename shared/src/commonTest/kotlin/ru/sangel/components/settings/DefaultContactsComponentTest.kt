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
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.users.UsersRepository
import ru.sangel.zaya.presentation.components.main.device.DefaultDeviceComponent
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import ru.sangel.zaya.presentation.components.main.settings.contacts.DefaultContactsComponent
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultContactsComponentTest {
    private val contactsRepository: ContactsRepository = mock()

    private val appPrefs: AppPrefs = mock()

    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())

    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultContactsComponent(
        componentContext = componentContext,
        contactsRepository = contactsRepository,
        coroutineContext = coroutineContext,
        appPrefs = appPrefs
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
    fun `WHEN initContacts is called THEN model is updated with allContacts and filteredContacts`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val contact1 = ContactUiEntity(1, "Alice", "8233333", false)
        val contact2 = ContactUiEntity(2, "Bob", "1234556", false)
        val contact3 = ContactUiEntity(3, "Charlie", "12345676543", true)

        val allContacts = listOf(contact1, contact2, contact3)
        val contacts = listOf(contact1, contact2)
        val favContacts = listOf(contact3)

        whenever(contactsRepository.getContacts()).thenReturn(allContacts)
        whenever(contactsRepository.favorites).thenReturn(flowOf(favContacts))

        component.initContacts()
        advanceUntilIdle()

        assertEquals(contacts, component.model.value.contacts)
        assertEquals(favContacts, component.model.value.favContacts)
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
        whenever(appPrefs.getValue(AppPrefs.ACCESS_TOKEN, null)).thenReturn(flowOf("access_token"))
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val contact = ContactUiEntity(
            id = 1,
            name = "Имя",
            phoneNumber = "phone",
            favorite = false,
        )
        component.addContact(contact)
        advanceUntilIdle()
        verify(contactsRepository).addFavorite( contact, "access_token")
    }

    @Test
    fun `WHEN deleteContact THEN check model`() = runTest{
        whenever(appPrefs.getValue(AppPrefs.ACCESS_TOKEN, null)).thenReturn(flowOf("access_token"))
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val contact = ContactUiEntity(
            id = 1,
            name = "Имя",
            phoneNumber = "phone",
            favorite = false,
        )
        component.deleteContact(contact)
        advanceUntilIdle()
        verify(contactsRepository).deleteFavorite(contact, "access_token")
    }

}