package ru.sangel.zaya.data

import io.ktor.client.call.body
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.statement.HttpResponse
import ru.sangel.zaya.AuthException
import ru.sangel.zaya.BadRequestException
import ru.sangel.zaya.ForbiddenException
import ru.sangel.zaya.ServerErrorException
import ru.sangel.zaya.UnknownApiException

open class BaseKtorfitSource {
    suspend fun <T> wrapKtorfitExceptionsExplicit(block: suspend () -> T): T {
        return try {
            block()
        } catch (e: ResponseException) {
            e.printStackTrace()
            val response: HttpResponse = e.response
            val statusCode = response.status.value
            when (statusCode) {
                400 -> throw BadRequestException()
                401 -> throw AuthException()
                403 -> throw ForbiddenException()
                404 -> throw UnknownApiException("Resource not found")
                else -> throw UnknownApiException("Unknown error with status $statusCode")
            }
        } catch (e: ServerResponseException) {
            e.printStackTrace()
            throw ServerErrorException()
        }catch (e: ConnectTimeoutException) {
            e.printStackTrace()
            throw e
        }catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
    suspend inline fun <reified T> wrapKtorfitExceptions(block: suspend () -> HttpResponse): T {
        return try {
            val response = block.invoke()
            response.body()
        }catch (e: ClientRequestException) {
            e.printStackTrace()
            val statusCode = e.response.status.value
            when (statusCode) {
                400 -> throw BadRequestException()
                401 -> throw AuthException()
                403 -> throw ForbiddenException()
                404 -> throw UnknownApiException("Resource not found")
                else -> throw UnknownApiException("Unknown error with status $statusCode")
            }
        } catch (e: ServerResponseException) {
            e.printStackTrace()
            throw ServerErrorException()
        }catch (e: ConnectTimeoutException) {
            e.printStackTrace()
            throw e
        }catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
