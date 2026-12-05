package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// View: hanya membaca uiState dan meneruskan aksi ke ViewModel, tanpa aturan bisnis
@Composable
fun FormLaporanScreen(
    // Di commonMain cara membuat ViewModel wajib ditulis
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
) {
    // StateFlow -> state Compose, layar ikut digambar ulang saat state berubah
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // KolomTeks dari Bagian 2 dipakai tanpa diubah
        KolomTeks("Judul", state.judul, vm::ubahJudul)

        state.galatJudul?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, vm::ubahDeskripsi)

        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }

        state.pesan?.let { Text(it) }
    }
}
