package com.example.laporkampus.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable


@Composable
fun TombolKembali(onKembali: () -> Unit) {
    IconButton(onClick = onKembali) {
        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali ke daftar laporan")
    }
}

@Composable
fun TombolTandaiSelesai(onTandai: () -> Unit) {
    IconButton(onClick = onTandai) {
        Icon(Icons.Default.CheckCircle, contentDescription = "Tandai laporan selesai")
    }
}

@Composable
fun TombolTambah(onTambah: () -> Unit) {
    IconButton(onClick = onTambah) {
        Icon(Icons.Default.Add, contentDescription = "Buat laporan")
    }
}
