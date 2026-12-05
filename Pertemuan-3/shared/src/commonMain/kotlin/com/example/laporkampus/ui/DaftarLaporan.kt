package com.example.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.StatusLaporan

// Selesai adalah data class, jadi dicek dengan !is; id terbesar = laporan terbaru
fun List<Laporan>.aktifTerbaru(): List<Laporan> =
    filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    modifier: Modifier = Modifier,
    onPilih: (Laporan) -> Unit = {},
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

@Composable
fun DaftarLaporanColumn(semua: List<Laporan>) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        semua.forEach { KartuLaporan(it) }
    }
}
