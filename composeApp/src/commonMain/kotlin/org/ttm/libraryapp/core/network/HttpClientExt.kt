package org.ttm.libraryapp.core.network

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException


suspend inline fun <reified T> safeApiCall(
     execute :  () -> HttpResponse
): LibraryAppResult<T, LibraryAppError> {
    return try {
        val response = execute()
        transformResult<T>(response)
    } catch (e: IOException) {
        LibraryAppResult.Failure(
            LibraryAppError(
                errorType = LibraryAppErrorEnums.Remote.NETWORK_ERROR,
                error = "Network error: ${e.message}"
            )
        )
    } catch (e: Exception) {
        LibraryAppResult.Failure(
            LibraryAppError(
                errorType = LibraryAppErrorEnums.Remote.UNKNOWN,
                error = "Unexpected error: ${e.message}"
            )
        )
    }
}



suspend inline fun <reified T>transformResult(httpResponse:  HttpResponse): LibraryAppResult<T, LibraryAppError> {
    when(httpResponse.status.value){
        in 200..299 ->{
           try {
               return LibraryAppResult.Success(httpResponse.body<T>())
           }catch (e: SerializationException){
               return LibraryAppResult.Failure(
                   LibraryAppError(
                       errorType = LibraryAppErrorEnums.Remote.JSON_PARSE_ERROR,
                       error = "Failed to parse successful response data: ${e.message}. Raw: ${httpResponse.bodyAsText()}"
                   )
               )
           }
            catch (e: Exception){
                return LibraryAppResult.Failure(
                    LibraryAppError(
                        errorType = LibraryAppErrorEnums.Remote.UNKNOWN,
                        error = "An unexpected error occurred during success body processing: ${e.message}. Raw: ${httpResponse.bodyAsText()}"
                    )
                )
            }
        }

        //Client Errors
        400 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.BAD_REQUEST
                )
            )
        }

        401 -> {
          return LibraryAppResult.Failure(
              responseToError(
                  httpResponse = httpResponse,
                  errorType = LibraryAppErrorEnums.Remote.UNAUTHORIZED
              )
          )
        }
        403 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.FORBIDDEN
                )
            )
        }
        404 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.NOT_FOUND
                )
            )
        }

        408 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.REQUEST_TIMEOUT
                )
            )
        }
        415 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.UNSUPPORTED_MEDIA_TYPE
                )
            )
        }
        429 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.TOO_MANY_REQUESTS
                )
            )
        }

    //Server Errors
        500 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.SERVER_ERROR
                )
            )
        }
        502 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.BAD_GATEWAY
                )
            )
        }

        504 -> {
            return LibraryAppResult.Failure(
                responseToError(
                    httpResponse = httpResponse,
                    errorType = LibraryAppErrorEnums.Remote.GATEWAY_TIMEOUT
                )
            )
        }
        else -> {
            return LibraryAppResult.Failure(
                LibraryAppError(
                    errorType = LibraryAppErrorEnums.Remote.SERVER_ERROR,
                    error = "Unknown error"
                )
            )

        }
    }
}

suspend inline fun responseToError(httpResponse: HttpResponse,
                                   errorType: LibraryAppErrorEnums
): LibraryAppError {
    try {
        val error = httpResponse.body<LibraryAppError>()
        error.errorType = errorType
        return error
    }catch (e: SerializationException){
        return LibraryAppError(
            errorType = LibraryAppErrorEnums.Remote.JSON_PARSE_ERROR,
            error = e.message ?: "Unknown error"
        )
    }catch (e: Exception){
        return LibraryAppError(
            errorType = LibraryAppErrorEnums.Remote.UNKNOWN,
            error = e.message ?: "Unknown error"
        )
    }
}
