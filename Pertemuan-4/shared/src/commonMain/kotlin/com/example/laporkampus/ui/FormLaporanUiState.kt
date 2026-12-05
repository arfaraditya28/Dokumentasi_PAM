package com.example.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null, // hanya ada setelah laporan terkirim
) {
    // Aturan bisnis: judul minimal 3 huruf (spasi di ujung tidak dihitung)
    private val judulValid: Boolean
        get() = judul.trim().length >= 3

    // Dihitung, tidak disimpan, jadi tidak mungkin tidak sinkron dengan isian
    val bisaKirim: Boolean
        get() = judulValid && lokasi.isNotBlank() && !sedangMengirim

    // Pesan galat juga diputuskan di sini; layar tinggal menampilkan
    val galatJudul: String?
        get() = if (judul.isNotBlank() && !judulValid) "Judul minimal 3 huruf" else null
}
