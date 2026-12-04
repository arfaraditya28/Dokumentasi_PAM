package com.example.dokumentasip4.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks(
            label = "Judul",
            value = judul,
            onValueChange = { judul = it }
        )

        KolomTeks(
            label = "Lokasi",
            value = lokasi,
            onValueChange = { lokasi = it }
        )

        KolomTeks(
            label = "Deskripsi",
            value = deskripsi,
            onValueChange = { deskripsi = it }
        )

        Text("Pratinjau: $judul di $lokasi")

        Button(
            onClick = {
                judul = ""
                lokasi = ""
                deskripsi = ""
            }
        ) {
            Text("Kosongkan")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormLaporanPreview() {
    MaterialTheme {
        FormLaporan()
    }
}