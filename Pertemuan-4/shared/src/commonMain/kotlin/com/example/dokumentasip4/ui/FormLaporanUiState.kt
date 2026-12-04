package com.example.dokumentasip4.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() &&
                lokasi.isNotBlank() &&
                !sedangMengirim
}