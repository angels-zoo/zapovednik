package ru.sangel.auth.ui.signUp.consents

import com.arkivanov.decompose.ComponentContext
import kotlinx.coroutines.Dispatchers
import ru.sangel.auth.ui.signUp.entities.Consent
import ru.sangel.zaya.presentation.components.BaseComponent
import kotlin.coroutines.CoroutineContext

class DefaultConsentTextComponent(
    override val consentType: Consent.ConsentType,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : BaseComponent(componentContext, coroutineContext), ConsentTextComponent
