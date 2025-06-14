package ru.sangel.utils

import ru.sangel.zaya.presentation.utils.Validator
import kotlin.test.Test
import kotlin.test.assertEquals

class ValidatorTest {

    @Test
    fun `test phone validator`() {
        val correctPhone = "+79932191534"
        assertEquals(true, Validator.isValidRussianPhoneNumber(correctPhone))
    }
}