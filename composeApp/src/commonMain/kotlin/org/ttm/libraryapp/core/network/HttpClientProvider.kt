package org.ttm.libraryapp.core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.ttm.libraryapp.core.utils.URL
import kotlin.time.Duration.Companion.seconds

object HttpClientProvider {

    val httpClient by lazy {
        HttpClient{

            //Json Serialization
            install(ContentNegotiation){
                //Configuration
                json(
                    Json {
                        ignoreUnknownKeys = true
                        explicitNulls = false
                        prettyPrint = true
                    }
                )

            }


            //Default Request
            install(DefaultRequest){
                url(URL)

                header(HttpHeaders.Accept , ContentType.Application.Json)
                header(HttpHeaders.ContentType , ContentType.Application.Json)
            }


            //Time out
            install(HttpTimeout){

                connectTimeoutMillis = 30.seconds.inWholeMilliseconds
                socketTimeoutMillis =  30.seconds.inWholeMilliseconds
                requestTimeoutMillis =  30.seconds.inWholeMilliseconds

            }

            //logging
            install(Logging){
                logger = object : Logger {
                    override fun log(message: String) {
                        println("KTOR LOG: $message")
                    }
                }
                level = LogLevel.ALL  // or HEADERS, BODY, INFO

            }
        }
    }
}