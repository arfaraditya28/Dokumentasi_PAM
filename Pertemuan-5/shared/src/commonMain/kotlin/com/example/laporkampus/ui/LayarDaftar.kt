package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.laporkampus.data.PenyimpananLaporan

// Event naik: layar hanya mengirim bukaDetail(id) / bukaForm()
@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            DaftarLaporan(daftar, onPilih = { bukaDetail(it.id) })
        }
    }
}
