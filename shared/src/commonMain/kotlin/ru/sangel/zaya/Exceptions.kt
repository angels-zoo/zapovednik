package ru.sangel.zaya

class UserNotFoundException() : NullPointerException("user_id")

class TokenNotFoundException() : NullPointerException()

class EmergencyNumberNotFoundException : NullPointerException("Emergency Number Not Found")

class LocationNotFoundException : NullPointerException("Location Not Found")

open class ApiException(message: String, cause: Throwable? = null) : Exception(message, cause)

class TokenExpiredException(message: String = "Token expired") : ApiException(message)

class AuthException(message: String = "Authentication error") : ApiException(message)

class BadRequestException(message: String = "Bad request") : ApiException(message)

class ForbiddenException(message: String = "Forbidden") : ApiException(message)

class ServerErrorException(message: String = "Server error") : ApiException(message)

class UnknownApiException(message: String = "Unknown API error") : ApiException(message)