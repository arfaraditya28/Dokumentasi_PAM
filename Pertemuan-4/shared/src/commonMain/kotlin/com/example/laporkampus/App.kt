package com.example.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.laporkampus.data.PenyimpananLaporan
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan
import com.example.laporkampus.ui.DaftarLaporan
import com.example.laporkampus.ui.FormLaporanScreen

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
)

@Composable
@Preview
fun App() = MaterialTheme {
    var diForm by remember { mutableStateOf(false) }
    // Layar daftar membaca PenyimpananLaporan, jadi laporan baru langsung muncul
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column {
        Button(onClick = { diForm = !diForm }) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        // Perpindahan layar dengan if hanya sementara, diganti navigasi di Modul 5
        if (diForm) FormLaporanScreen() else DaftarLaporan(daftar, onPilih = { })
    }
}
