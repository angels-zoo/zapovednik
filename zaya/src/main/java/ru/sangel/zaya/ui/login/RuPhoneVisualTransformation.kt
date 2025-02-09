package ru.sangel.zaya.ui.login

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import ru.sangel.zaya.presentation.components.login.signIn.DefaultSignInComponent

class RuPhoneVisualTransformation : VisualTransformation {

    companion object {
        private const val INPUT = 993_219_15_13
        private const val FORMATTED_NUMBER = "___ ___ __ __"
    }

    private val spacePositions = listOf(3, 6, 8)
    private val maxDigits = 10  // Typically for a Russian number (after +7)

    override fun filter(text: AnnotatedString): TransformedText {
        // 1) Keep digits only
        val digits = text.text.filter { it.isDigit() }

        // 2) Truncate to maxDigits (10 here, but you can adjust as needed)
        val truncatedDigits = digits.take(maxDigits)

        // 3) Pad the truncated digits with underscores to always display 10 characters
        //    The user-typed digits occupy the start, the rest are underscores.
        val paddedDigits = truncatedDigits.padEnd(maxDigits, '_')  // e.g., "12345_____" if only 5 digits typed

        // 4) Insert spaces into the padded string at indices 3, 6, 8
        val transformedTextBuilder = StringBuilder()
        paddedDigits.forEachIndexed { index, c ->
            if (index in spacePositions) {
                transformedTextBuilder.append(' ')
            }
            transformedTextBuilder.append(c)
        }
        val transformedText = transformedTextBuilder.toString()  // e.g., "123 45_ ___ _"

        // 5) Build the AnnotatedString
        val out = AnnotatedString(transformedText)

        // 6) Create OffsetMapping to handle cursor movement between
        //    the original unmasked text (digits only) and the transformed text (with underscores + spaces).
        val offsetMapping = object : OffsetMapping {

            // originalToTransformed:
            // Maps an offset in the original (0..length of typed digits) to
            // the offset in the transformed text (with spaces).
            override fun originalToTransformed(offset: Int): Int {
                // offset is a position in the *original typed digits*, ignoring underscores.
                // We add 1 for each space position that is strictly *before* this offset.
                // For example, if offset=4, and we have a space after index=3, we add +1.
                var transformedOffset = offset
                spacePositions.forEach { spaceIndex ->
                    if (offset > spaceIndex) transformedOffset++
                }
                // Clamp so we don’t go past the transformed text length
                return transformedOffset.coerceAtMost(out.length)
            }

            // transformedToOriginal:
            // Maps an offset in the transformed text (with spaces + underscores)
            // back to the original typed digits offset (0..length of typed digits).
            override fun transformedToOriginal(offset: Int): Int {
                // For each space that is *before* the current transformed offset, subtract 1.
                var originalOffset = offset
                spacePositions.forEach { spaceIndex ->
                    if (offset > spaceIndex) originalOffset--
                }
                // Clamp so we don’t go past the actual typed digits length
                return originalOffset.coerceAtMost(truncatedDigits.length)
            }
        }

        return TransformedText(out, offsetMapping)
    }
}