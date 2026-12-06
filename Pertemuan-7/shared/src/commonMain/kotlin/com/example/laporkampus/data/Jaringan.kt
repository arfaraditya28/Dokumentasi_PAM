package com.example.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun buatClient(): HttpClient = HttpClient { pasang() }

fun buatClient(engine: HttpClientEngine): HttpClient = HttpClient(engine) { pasang() }

private fun HttpClientConfig<*>.pasang() {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true // kode selain 2xx dilempar sebagai exception
}
