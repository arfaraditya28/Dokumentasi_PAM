package com.example.laporkampus.data

import com.example.laporkampus.contoh
import com.example.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Tempat penyimpanan sementara yang dibaca form (menulis) dan layar daftar (membaca)
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contoh) // tiga laporan dari Modul 3
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    // List baru = list lama + laporan baru (tidak mengubah list lama)
    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi, null)
    }
}
