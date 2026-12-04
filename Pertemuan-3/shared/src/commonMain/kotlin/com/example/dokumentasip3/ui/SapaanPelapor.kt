package com.example.dokumentasip3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Sapaan untuk pelapor yang dipakai bersama oleh aplikasi Desktop dan Android.
 */
@Composable
fun SapaanPelapor(
    namaPelapor: String = "Pelapor",
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Halo, $namaPelapor!",
            style = MaterialTheme.typography.headlineSmall,
        )
        Text(
            text = "Terima kasih sudah mengirim laporan hari ini.",
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SapaanPelaporPreview() {
    MaterialTheme {
        SapaanPelapor(namaPelapor = "Budi")
    }
}
