package com.example.laporkampus.ui

import com.example.laporkampus.model.Laporan

const val PESAN_TERKIRIM = "Laporan terkirim"

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
) {
    private val judulValid: Boolean
        get() = judul.trim().length >= 3

    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    val galatJudul: String?
        get() = if (judul.isNotBlank() && !judulValid) "Judul minimal 3 huruf" else null
}

fun FormLaporanUiState.keLaporan() = Laporan(0, judul.trim(), lokasi.trim(), null)
