package com.example.laporkampus.platform

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

// Kamera iOS (UIImagePickerController + AVCaptureDevice) butuh Mac untuk diuji.
// Sementara: fitur berkurang, laporan tetap bisa dikirim tanpa foto.
@Composable
actual fun FotoBukti(onFoto: (ByteArray?) -> Unit) {
    Text(
        "Foto bukti belum tersedia di iOS. Laporan tetap bisa dikirim tanpa foto.",
        style = MaterialTheme.typography.bodySmall,
    )
}
