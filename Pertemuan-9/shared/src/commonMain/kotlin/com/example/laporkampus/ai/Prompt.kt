package com.example.laporkampus.ai

fun susunPrompt(deskripsi: String) = buildString {
    // peran
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    // konteks
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    appendLine("Pilih gedung Tidak disebut bila pelapor tidak menulis nama gedung.")
    // format
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    // contoh
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("kategori Listrik, gedung GKU 2, urgensi Rendah.")
    // Deskripsi pengguna selalu paling akhir, setelah semua aturan
    append("Deskripsi pelapor: $deskripsi")
}
