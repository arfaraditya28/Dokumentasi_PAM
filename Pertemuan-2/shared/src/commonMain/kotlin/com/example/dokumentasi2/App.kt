package com.example.dokumentasi2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dokumentasi2.data.SumberLaporanPalsu
import com.example.dokumentasi2.model.Laporan
import com.example.dokumentasi2.model.label
import com.example.dokumentasi2.model.ringkas
import com.example.dokumentasi2.model.teksFoto

@Composable
@Preview
fun App() {
    MaterialTheme {
        val sumber = remember { SumberLaporanPalsu() }
        var putaran by remember { mutableStateOf(0) }
        var laporan by remember { mutableStateOf<Laporan?>(null) }

        LaunchedEffect(putaran) {
            laporan = null
            sumber.pantau(7).collect { laporan = it }
        }

        Column(
            modifier = Modifier.safeContentPadding().fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("LaporKampus", style = MaterialTheme.typography.headlineMedium)
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    val l = laporan
                    if (l == null) {
                        Text("Memuat laporan...")
                    } else {
                        Text(l.ringkas(), style = MaterialTheme.typography.titleMedium)
                        Text("Foto: ${l.teksFoto()}")
                        Text("Status: ${l.status.label()}")
                    }
                }
            }
            Button(onClick = { putaran++ }) { Text("Pantau ulang") }
        }
    }
}
