package com.example.laporkampus.platform

import android.graphics.Bitmap
import androidx.compose.runtime.Composable
import com.example.laporkampus.ui.TombolFoto
import java.io.ByteArrayOutputStream

@Composable
actual fun FotoBukti(onFoto: (ByteArray?) -> Unit) {
    TombolFoto { bitmap -> onFoto(bitmap?.keJpeg()) }
}

// Bitmap hanya ada di Android, jadi diubah ke ByteArray (JPEG kualitas 85)
private fun Bitmap.keJpeg(): ByteArray {
    val keluar = ByteArrayOutputStream()
    compress(Bitmap.CompressFormat.JPEG, 85, keluar)
    return keluar.toByteArray()
}
