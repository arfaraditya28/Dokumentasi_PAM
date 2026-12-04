package com.example.dokumentasip3.latihan

import androidx.compose.runtime.Composable
import com.example.dokumentasip3.ui.SapaanPelapor

// Perbaikan: fungsi yang memanggil @Composable juga harus @Composable.
@Composable
fun tampilkanSapaanPelapor() {
    SapaanPelapor(namaPelapor = "Arfa")
}
