package ru.sangel.zaya.presentation.utils

object Validator {

    private const val PHONE_PATTERN = """^(8|\+7)[\- ]?\(?\d{3}\)?[\- ]?\d{3}[\- ]?\d{2}[\- ]?\d{2}${'$'}"""
    fun isValidRussianPhoneNumber(string: String) = Regex(PHONE_PATTERN).matches(string)

    private const val EMAIL_PATTERN = "^[\\w.А-я]+@([А-я\\w-]+\\.)+[А-я\\w-]{2,4}$"
    fun isValidEmail(string: String): Boolean = Regex(EMAIL_PATTERN).matches(string)
}