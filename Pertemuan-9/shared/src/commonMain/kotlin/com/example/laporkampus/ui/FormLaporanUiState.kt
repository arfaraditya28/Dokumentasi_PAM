package com.example.laporkampus.ui

const val PESAN_TERKIRIM = "Laporan terkirim"

// 1 = Rendah, 2 = Sedang, 3 = Tinggi
val LABEL_PRIORITAS = mapOf(1 to "Rendah", 2 to "Sedang", 3 to "Tinggi")

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val kategori: String? = null,
    val prioritas: Int = 1,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
    val foto: ByteArray? = null,
) {
    private val judulValid: Boolean
        get() = judul.trim().length >= 3

    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    val galatJudul: String?
        get() = if (judul.isNotBlank() && !judulValid) "Judul minimal 3 huruf" else null
}
