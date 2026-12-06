package com.example.laporkampus.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu ditangani"
    is StatusLaporan.Diproses -> "Sedang diproses oleh $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}
