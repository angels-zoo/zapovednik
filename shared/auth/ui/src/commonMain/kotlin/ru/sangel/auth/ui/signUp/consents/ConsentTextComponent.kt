package ru.sangel.auth.ui.signUp.consents

import ru.sangel.auth.ui.signUp.entities.Consent


interface ConsentTextComponent {
    val consentType: Consent.ConsentType
}
