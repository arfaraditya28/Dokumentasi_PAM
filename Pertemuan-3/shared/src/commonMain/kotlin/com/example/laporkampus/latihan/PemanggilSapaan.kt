package com.example.laporkampus.latihan

import androidx.compose.runtime.Composable
import com.example.laporkampus.ui.SapaanPelapor

// Tanpa @Composable: "@Composable invocations can only happen from the context of a @Composable function"
@Composable
fun PanggilSapaan() {
    SapaanPelapor("Rina")
}
