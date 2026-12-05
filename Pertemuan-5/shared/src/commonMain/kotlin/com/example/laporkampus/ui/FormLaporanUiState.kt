package com.example.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null, // terisi setelah laporan terkirim, dipakai untuk kembali ke daftar
) {
    private val judulValid: Boolean
        get() = judul.trim().length >= 3

    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    val galatJudul: String?
        get() = if (judul.isNotBlank() && !judulValid) "Judul minimal 3 huruf" else null
}
