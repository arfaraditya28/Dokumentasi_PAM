package com.example.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DaftarScreen(vm: DaftarViewModel, bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    val menyegarkan by vm.menyegarkan.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            pesan?.let { teks ->
                Row(
                    Modifier.fillMaxWidth().background(Color(0xFFF6EDCF)).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(teks, Modifier.weight(1f))
                    TextButton(onClick = vm::segarkan) { Text("Coba lagi") }
                }
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                when {
                    laporan.isNotEmpty() ->
                        DaftarLaporan(laporan, Modifier.fillMaxSize(), onPilih = { bukaDetail(it.id) })
                    menyegarkan -> CircularProgressIndicator()
                    else -> Text("Belum ada laporan. Tekan + untuk membuat laporan.")
                }
            }
        }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(pesan)
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}
