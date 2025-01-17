package ru.sangel.zaya.ui.login

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import ru.sangel.zaya.presentation.components.login.signIn.DefaultSignInComponent

class RuPhoneVisualTransformation : VisualTransformation {

    companion object {
        private const val INPUT = 993_219_15_13
        private const val FORMATTED_NUMBER = "+7 (___) ___-__-__"
    }

    override fun filter(text: AnnotatedString): TransformedText {
        val digits = DefaultSignInComponent.NUMBERS_AFTER_COUNTRY_CODE
        val trimmed = if (text.text.length >= digits) text.text.substring(0..<digits) else text.text

        var out = if (trimmed.isNotEmpty()) "+7 (" else ""

        for (i in trimmed.indices) {
            out += trimmed[i]
            if (i == 2) out += ") "
            if (i == 5) out += "-"
            if (i == 7) out += "-"
        }
        return TransformedText(AnnotatedString(out), phoneNumberOffsetTranslator)
    }

    private val phoneNumberOffsetTranslator = object : OffsetMapping {

        override fun originalToTransformed(offset: Int): Int =
            when (offset) {
                0 -> 0
                in 1..2 -> offset + 4
                in 3..5 -> offset + 6
                in 6..7 -> offset + 7
                else -> offset + 8
            }

        override fun transformedToOriginal(offset: Int): Int =
            when (offset) {
                in 0..4 -> 0
                in 5..6 -> offset - 4
                in 7..10 -> offset - 6
                else -> offset - 8
            }
    }
}