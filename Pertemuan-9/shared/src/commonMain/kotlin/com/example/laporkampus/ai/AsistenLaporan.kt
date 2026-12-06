package com.example.laporkampus.ai

import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

// Dipakai saat mengembangkan layar, demo saat kuota habis, dan iOS (belum ada kunci)
class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        return Result.success(SaranLaporan("AC", "GKU 1", "Sedang", "data palsu"))
    }
}

// Selalu gagal, untuk memastikan layar menampilkan Gagal tanpa crash
class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(Exception("Simulasi Gemini gagal"))
}
