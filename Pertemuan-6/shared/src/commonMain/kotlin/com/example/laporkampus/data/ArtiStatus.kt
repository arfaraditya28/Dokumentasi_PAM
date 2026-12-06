package com.example.laporkampus.data

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Pengalihan (Redirect)"
    in 400..499 -> "Kesalahan dari sisi klien"
    in 500..599 -> "Kesalahan dari sisi server"
    else -> "Kode status tidak dikenal"
}
