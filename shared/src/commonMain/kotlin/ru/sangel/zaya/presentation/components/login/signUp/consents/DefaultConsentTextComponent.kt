package ru.sangel.zaya.presentation.components.login.signUp.consents

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import kotlinx.coroutines.Dispatchers
import ru.sangel.zaya.presentation.components.BaseComponent
import ru.sangel.zaya.presentation.components.login.signUp.entities.Consent
import kotlin.coroutines.CoroutineContext

class DefaultConsentTextComponent(
    override val consentType: Consent.ConsentType,
    componentContext: ComponentContext,
    coroutineContext: CoroutineContext = Dispatchers.IO
) : BaseComponent(componentContext, coroutineContext), ConsentTextComponent