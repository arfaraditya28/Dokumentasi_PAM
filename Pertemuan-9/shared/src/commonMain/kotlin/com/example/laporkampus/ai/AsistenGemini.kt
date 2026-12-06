package com.example.laporkampus.ai

import com.example.laporkampus.data.buatClient
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

// Cocokkan dengan daftar model di dokumentasi Gemini. Model kedua dipakai saat model pertama sibuk (503)
val GEMINI_MODEL = listOf("gemini-3.5-flash-lite", "gemini-3.1-flash-lite")

fun urlGemini(model: String) = "$GEMINI_BASE_URL/$model:generateContent"

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String,
) : AsistenLaporan {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(isi: String): Result<SaranLaporan> = try {
        var jawab: GeminiResponse? = null
        for ((i, model) in GEMINI_MODEL.withIndex()) {
            try {
                jawab = client.post(urlGemini(model)) {
                    header("x-goog-api-key", kunci) // sesuai contoh curl dari AI Studio
                    contentType(ContentType.Application.Json)
                    setBody(permintaan(susunPrompt(isi)))
                }.body()
                break
            } catch (e: ServerResponseException) {
                // Hanya 503 yang dicoba ke model cadangan; error lain langsung jadi failure
                if (e.response.status != HttpStatusCode.ServiceUnavailable || i == GEMINI_MODEL.lastIndex) throw e
            }
        }
        // JSON saran ada di dalam teks: candidates -> content -> parts -> text
        val teks = jawab?.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        Result.success(json.decodeFromString<SaranLaporan>(teks))
    } catch (e: CancellationException) {
        throw e // pembatalan coroutine jangan ikut ditelan
    } catch (e: Exception) {
        Result.failure(e)
    }
}

// Dipanggil dari MainActivity, karena modul androidApp tidak melihat Ktor secara langsung
fun buatAsistenGemini(kunci: String): AsistenLaporan = AsistenGemini(buatClient(timeoutMs = 15_000), kunci)
