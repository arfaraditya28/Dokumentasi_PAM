package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.laporkampus.model.Laporan

@Composable
fun LayarUtama(semua: List<Laporan>) {
    val tampil = semua.aktifTerbaru()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Modul 5 */ }) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            DaftarLaporan(tampil, onPilih = { println("Dipilih #${it.id}") })
        }
    }
}
