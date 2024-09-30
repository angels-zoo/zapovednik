@file:OptIn(ExperimentalCoroutinesApi::class)

package ru.sangel.components.settings

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.kotlin.whenever
import ru.sangel.zaya.ShowLocationTo
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import ru.sangel.zaya.presentation.components.main.settings.privacy.DefaultPrivacyComponent
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultPrivacyComponentTest {

    private val componentContext: ComponentContext = DefaultComponentContext(LifecycleRegistry())
    private val testDispatcher = StandardTestDispatcher()
    private val contactsRepository: ContactsRepository = mock()
    private val appPrefs: AppPrefs = mock()
    private val component = DefaultPrivacyComponent(
        componentContext = componentContext,
        contactsRepository = contactsRepository,
        appPrefs = appPrefs,
        coroutineContext = testDispatcher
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
    fun `WHEN changeShowLocationTo THEN check model`() {
        val showLocationTo = ShowLocationTo.ALL
        component.changeShowLocationTo(showLocationTo)
        assertEquals(showLocationTo, component.model.value.selectedShowLocationTo)

        val showLocationToNew = ShowLocationTo.ALL
        component.changeShowLocationTo(showLocationToNew)
        assertEquals(showLocationToNew, component.model.value.selectedShowLocationTo)
    }

    @Test
    fun `WHEN created THEN check contacts preview`() = runTest {
        whenever(contactsRepository.favorites).thenReturn(
            flow<List<ContactUiEntity>> { emit(listOf(ContactUiEntity.dummy())) }
        )
        val component = DefaultPrivacyComponent(
            componentContext = componentContext,
            contactsRepository = contactsRepository,
            appPrefs = appPrefs,
            coroutineContext = testDispatcher
        )
        println(contactsRepository.favorites.first())
        assertEquals(ContactUiEntity.dummy().name + " ", component.model.value.contactsPreview)
        verify(contactsRepository).favorites
    }

}