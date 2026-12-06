package com.example.laporkampus

import com.example.laporkampus.data.LaporanApi
import com.example.laporkampus.data.LaporanDto
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.data.artiStatus
import com.example.laporkampus.data.buatClient
import com.example.laporkampus.data.pesanUntuk
import com.example.laporkampus.model.StatusLaporan
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

private const val JSON_LAPORAN = """
{"id": 7, "judul": "AC mati", "lokasi": "GKU 1 R201", "status": "Diproses",
 "petugas": "Pak Joko", "dibuatPada": "2026-10-05"}
"""

class JaringanTest {
    private fun sumberDengan(status: HttpStatusCode, body: String) = SumberLaporanJaringan(
        LaporanApi(buatClient(MockEngine {
            respond(body, status, headersOf(HttpHeaders.ContentType, "application/json"))
        }))
    )

    @Test
    fun artiStatus301AdalahPengalihan() {
        assertEquals("Pengalihan (Redirect)", artiStatus(301))
    }

    @Test
    fun tanpaIgnoreUnknownKeysKunciTambahanGagal() {
        assertFailsWith<SerializationException> {
            Json.decodeFromString<LaporanDto>(JSON_LAPORAN)
        }
    }

    @Test
    fun dtoDiterjemahkanKeLaporan() = runTest {
        val laporan = sumberDengan(HttpStatusCode.OK, JSON_LAPORAN).ambil(7)
        assertEquals(StatusLaporan.Diproses("Pak Joko"), laporan.status)
    }

    @Test
    fun kode404JadiPesanTidakDitemukan() = runTest {
        val e = assertFailsWith<Exception> { sumberDengan(HttpStatusCode.NotFound, "{}").ambil(999) }
        assertEquals("Laporan tidak ditemukan.", pesanUntuk(e))
    }
}
