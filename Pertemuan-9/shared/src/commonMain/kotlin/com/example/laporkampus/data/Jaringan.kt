package com.example.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Gemini butuh waktu menyusun jawaban, jadi timeout-nya dibuat lebih longgar
fun buatClient(timeoutMs: Long = 10_000): HttpClient = HttpClient { pasang(timeoutMs) }

fun buatClient(engine: HttpClientEngine): HttpClient = HttpClient(engine) { pasang(10_000) }

private fun HttpClientConfig<*>.pasang(timeoutMs: Long) {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = timeoutMs
    }
    expectSuccess = true // kode selain 2xx dilempar sebagai exception
}
