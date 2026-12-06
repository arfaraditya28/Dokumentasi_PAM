package com.example.laporkampus.platform

// Versi palsu untuk pengujian (dipakai lagi di unit test Pertemuan 10).
// Tidak menampilkan notifikasi sungguhan, hanya mencatat pesannya.
class PemberitahuPalsu : Pemberitahu {
    val daftarPesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        daftarPesan.add("$judul: $isi")
    }
}
