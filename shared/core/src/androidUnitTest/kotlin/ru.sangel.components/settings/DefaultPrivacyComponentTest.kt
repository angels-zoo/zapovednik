@file:OptIn(ExperimentalCoroutinesApi::class)

package ru.sangel.components.settings

import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import ru.sangel.zaya.data.contacts.ContactsRepository
import ru.sangel.zaya.data.settings.AppPrefs
import ru.sangel.zaya.data.users.UsersRemoteRepository
import ru.sangel.zaya.presentation.components.main.settings.contacts.ContactUiEntity
import ru.sangel.zaya.presentation.components.main.settings.privacy.DefaultPrivacyComponent
import ru.sangel.zaya.presentation.components.main.settings.privacy.DefaultPrivacyComponent.Companion.MAX_DISPLAYED_CONTACTS
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultPrivacyComponentTest {

    private val contactsRepository: ContactsRepository = mock()
    private val usersRepository: UsersRemoteRepository = mock()
    private val appPrefs: AppPrefs = mock()
    private fun buildTestComponent(
        coroutineContext: CoroutineContext = StandardTestDispatcher(TestCoroutineScheduler())
    ) = DefaultPrivacyComponent(
        usersRepository = usersRepository,
        contactsRepository = contactsRepository,
        appPrefs = appPrefs,
        componentContext = DefaultComponentContext(LifecycleRegistry()),
        coroutineContext = coroutineContext
    )

    @Test
    fun `WHEN created THEN check contacts preview`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        whenever(contactsRepository.favorites).thenReturn(
            flow { emit(listOf(ContactUiEntity.stub())) }
        )
        advanceUntilIdle()
        assertEquals("${ContactUiEntity.stub().name} ", component.model.value.contactsPreviewText)
    }

    @Test
    fun `WHEN created AND many favorite contacts THEN check contacts preview`() = runTest {
        val dispatcher = StandardTestDispatcher(testScheduler)
        val component = buildTestComponent(dispatcher)
        val tooLargeListSize = 5
        whenever(contactsRepository.favorites).thenReturn(
            flow { emit(List(tooLargeListSize) { ContactUiEntity.stub() }) }
        )
        advanceUntilIdle()
        assert(component.model.value.contactsPreviewText.endsWith("и еще ${tooLargeListSize - MAX_DISPLAYED_CONTACTS}"))
    }

}