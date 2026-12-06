package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(vm: AsistenViewModel, pakai: (SaranLaporan) -> Unit) {
    val ui by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Asisten Laporan", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
        )
        Text(
            "Teks ini diproses layanan AI. Jangan tulis NIM, nomor HP, atau nama orang.",
            style = MaterialTheme.typography.bodySmall,
        )
        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && ui != AsistenUiState.Memuat,
        ) { Text("Minta saran") }

        when (val s = ui) {
            AsistenUiState.Kosong -> Unit
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = { pakai(s.isi) },
                onAbaikan = vm::abaikan,
            )
            is AsistenUiState.Gagal -> Text(s.pesan, color = MaterialTheme.colorScheme.error)
        }
    }
}
