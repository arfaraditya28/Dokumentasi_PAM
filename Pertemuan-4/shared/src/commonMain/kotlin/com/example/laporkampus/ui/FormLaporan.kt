package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Versi Bagian 2 (sebelum ViewModel): FormLaporan satu-satunya pemilik state.
@Composable
fun FormLaporan() {
    // remember + mutableStateOf: Compose tahu ada perubahan, dan nilainya tidak reset saat recomposition
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // State turun (judul), event naik ({ judul = it })
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        KolomTeks("Deskripsi", deskripsi) { deskripsi = it }

        Text("Pratinjau: $judul di $lokasi")

        // Bisa mengosongkan dari luar karena state ada di sini, bukan di dalam KolomTeks
        Button(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) {
            Text("Kosongkan")
        }
    }
}
