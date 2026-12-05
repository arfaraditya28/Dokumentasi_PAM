package com.example.dokumentasi2.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()

fun Laporan.teksFoto(): String = fotoUrl ?: "Belum ada foto"

fun List<Laporan>.belumDitangani(): List<Laporan> =
    filter { it.status is StatusLaporan.Baru }
