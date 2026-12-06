package com.example.laporkampus.platform

// Fitur yang butuh Context/keadaan: pakai interface, implementasinya diberikan dari titik masuk.
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}
