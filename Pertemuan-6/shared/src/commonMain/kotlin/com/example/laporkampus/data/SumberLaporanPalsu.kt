package com.example.laporkampus.data

import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

private val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
)

class SumberLaporanPalsu(awal: List<Laporan> = contoh) : Sumber<Laporan> {
    private val daftar = MutableStateFlow(awal)

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }

    override suspend fun ambil(id: Int) = daftar.value.first { it.id == id }

    override fun pantau(id: Int) = daftar.map { semua -> semua.first { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        val tersimpan = baru.copy(id = daftar.value.size + 1)
        daftar.update { it + tersimpan }
        return tersimpan
    }
}
