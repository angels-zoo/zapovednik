package ru.sangel.zaya.presentation.components.main.settings.account.root

import android.net.Uri
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.update
import kotlinx.coroutines.Dispatchers
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import ru.sangel.zaya.data.users.user_local.UserLocalRepository
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.main.settings.account.root.AccountRootComponent.Model
import kotlin.coroutines.CoroutineContext

class DefaultAccountRootComponent(
    private val navigateToPaymentData: () -> Unit,
    private val navigateToContacts: () -> Unit,
    private val navigateToPassportData: () -> Unit,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : AccountRootComponent, BaseComponent(componentContext, coroutineContext), KoinComponent {

    private val userRepo: UserLocalRepository by inject()

    private val _model = MutableValue(Model())
    override val model: Value<Model> = _model

    init {
        updateUserImageUri()
    }

    override fun navigateToPassportData() = navigateToPassportData.invoke()
    override fun navigateToPaymentData() = navigateToPaymentData.invoke()
    override fun navigateToContacts() = navigateToContacts.invoke()
    override fun setUserImageUri(uri: Uri) {
        userRepo.setUserImage(uri)
        updateUserImageUri()
    }

    private fun updateUserImageUri() {
        coroutineScope.launchWithExceptionHandler {
            val imageFilePath = userRepo.getMyUser().imageFilePath
            _model.value = Model(imageFilePath = imageFilePath)
        }
    }

}