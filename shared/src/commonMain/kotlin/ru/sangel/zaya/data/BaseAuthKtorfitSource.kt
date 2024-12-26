package ru.sangel.zaya.data

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.AuthException

open class BaseAuthKtorfitSource{
    suspend inline fun <reified T> wrapKtorfitExceptions(block: suspend () -> HttpResponse): T {
        return try {
            val response = block.invoke()

            val statusCode = response.status.value
            if (statusCode >= 400) throw AuthException("Auth error")

            val body: T = response.body()
            body
        } catch (e: Exception) {
            throw AuthException("Auth error")
        }
    }
}