package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laporkampus.ai.KATEGORI
import com.example.laporkampus.platform.FotoBukti
import com.example.laporkampus.platform.vibrate

@Composable
fun FormLaporanScreen(vm: FormLaporanViewModel, selesai: () -> Unit) {
    val state by vm.uiState.collectAsState()

    // Hanya kembali ke daftar kalau benar-benar terkirim, bukan saat gagal
    LaunchedEffect(state.pesan) {
        if (state.pesan == PESAN_TERKIRIM) {
            vibrate()
            selesai()
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        state.galatJudul?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)

        Text("Kategori")
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            KATEGORI.forEach { k ->
                FilterChip(
                    selected = state.kategori == k,
                    onClick = { vm.ubahKategori(k) },
                    label = { Text(k) },
                )
            }
        }

        Text("Prioritas")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LABEL_PRIORITAS.forEach { (nilai, label) ->
                FilterChip(
                    selected = state.prioritas == nilai,
                    onClick = { vm.ubahPrioritas(nilai) },
                    label = { Text(label) },
                )
            }
        }
        // Foto bukti opsional: tanpa izin kamera, laporan tetap bisa dikirim
        FotoBukti(onFoto = vm::lampirkanFoto)
        state.foto?.let { Text("Foto terlampir, ${it.size / 1024} KB") }

        Text(
            "Isian tersimpan otomatis sebagai draf.",
            style = MaterialTheme.typography.bodySmall,
        )

        state.pesan?.takeIf { it != PESAN_TERKIRIM }?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }
    }
}
