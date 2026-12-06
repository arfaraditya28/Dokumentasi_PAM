package com.example.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.example.laporkampus.database.AppDatabase
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.example.laporkampus.database.Laporan as LaporanRow

data class DrafLaporan(
    val judul: String,
    val lokasi: String,
    val prioritas: Int,
)

fun LaporanRow.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    },
)

// Offline-first: layar membaca database, jaringan hanya menyegarkan isinya
class SumberLaporanOffline(
    private val database: AppDatabase,
    private val api: LaporanApi,
) {
    private val q = database.laporanQueries

    fun pantauSemua(): Flow<List<Laporan>> =
        q.semua()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { daftar -> daftar.map { row -> row.keLaporan() } }

    fun pantau(id: Int): Flow<Laporan?> =
        q.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)
            .map { it?.keLaporan() }

    // Ambil dari server dulu: kalau gagal, data lama di database tetap aman
    suspend fun segarkan() {
        val laporanServer = api.semua()

        withContext(Dispatchers.IO) {
            database.transaction {
                q.hapusSemua()
                laporanServer.forEach { laporan ->
                    q.simpan(
                        id = laporan.id.toLong(),
                        judul = laporan.judul,
                        lokasi = laporan.lokasi,
                        fotoUrl = null,
                        status = laporan.status,
                        petugas = laporan.petugas,
                        catatan = laporan.catatan,
                    )
                }
            }
        }
    }

    suspend fun kirim(judul: String, lokasi: String) {
        val tersimpan = api.kirim(LaporanBaruDto(judul, lokasi))
        withContext(Dispatchers.IO) {
            q.simpan(
                id = tersimpan.id.toLong(),
                judul = tersimpan.judul,
                lokasi = tersimpan.lokasi,
                fotoUrl = null,
                status = tersimpan.status,
                petugas = tersimpan.petugas,
                catatan = tersimpan.catatan,
            )
            q.hapusDraf()
        }
    }

    suspend fun ambilDraf(): DrafLaporan? = withContext(Dispatchers.IO) {
        q.ambilDraf().executeAsOneOrNull()?.let {
            DrafLaporan(it.judul, it.lokasi, it.prioritas.toInt())
        }
    }

    suspend fun simpanDraf(draf: DrafLaporan) = withContext(Dispatchers.IO) {
        q.simpanDraf(draf.judul, draf.lokasi, draf.prioritas.toLong())
    }

    suspend fun hapusDraf() = withContext(Dispatchers.IO) {
        q.hapusDraf()
    }
}
