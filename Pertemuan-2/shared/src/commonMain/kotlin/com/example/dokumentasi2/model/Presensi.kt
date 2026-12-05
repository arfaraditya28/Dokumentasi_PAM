package com.example.dokumentasi2.model

data class Presensi(
    val id: Int,
    val nim: String,
    val namaAnggota: String,
    val kegiatanId: Int,
    val waktuPresensi: String,
    val fotoBukti: String?, // boleh kosong
    val status: StatusPresensi = StatusPresensi.Diajukan
)

data class Kegiatan(
    val id: Int,
    val nama: String,
    val lokasi: String,
    val tanggal: String,
    val deskripsi: String? // boleh kosong
)

sealed class StatusPresensi {
    data object Diajukan : StatusPresensi()
    data class Disetujui(val verifikator: String) : StatusPresensi()
    data class Ditolak(val alasan: String) : StatusPresensi()
}

fun StatusPresensi.label(): String = when (this) {
    StatusPresensi.Diajukan -> "Menunggu verifikasi"
    is StatusPresensi.Disetujui -> "Disetujui oleh $verifikator"
    is StatusPresensi.Ditolak -> "Ditolak: $alasan"
}

fun Presensi.ringkas(): String = "#$id $namaAnggota ($nim), $waktuPresensi"
