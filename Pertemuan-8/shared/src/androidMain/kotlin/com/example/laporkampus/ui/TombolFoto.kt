package com.example.laporkampus.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun TombolFoto(onFotoDiambil: (Bitmap?) -> Unit) {
    val context = LocalContext.current
    var tampilkanPengaturan by remember { mutableStateOf(false) }

    val kameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        onFotoDiambil(bitmap)
    }

    // Meminta izin kamera saat tombol ditekan, bukan saat aplikasi dibuka
    val izinLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            tampilkanPengaturan = false
            kameraLauncher.launch(null)
        } else {
            // Ditolak sekali atau permanen (dua kali): form tetap jalan tanpa foto
            tampilkanPengaturan = true
            onFotoDiambil(null)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Button(onClick = {
            if (context.checkSelfPermission(Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED
            ) {
                kameraLauncher.launch(null)
            } else {
                izinLauncher.launch(Manifest.permission.CAMERA)
            }
        }) {
            Text("Ambil Foto")
        }

        if (tampilkanPengaturan) {
            Text(
                "Izin kamera ditolak. Foto membantu petugas melihat kerusakan, " +
                    "tetapi laporan tetap bisa dikirim tanpa foto.",
                style = MaterialTheme.typography.bodySmall,
            )
            OutlinedButton(onClick = {
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", context.packageName, null)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            }) {
                Text("Buka Pengaturan")
            }
        }
    }
}
