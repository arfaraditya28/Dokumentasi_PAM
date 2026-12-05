package com.example.dokumentasi2.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?, // boleh kosong
    val status: StatusLaporan = StatusLaporan.Baru
)
