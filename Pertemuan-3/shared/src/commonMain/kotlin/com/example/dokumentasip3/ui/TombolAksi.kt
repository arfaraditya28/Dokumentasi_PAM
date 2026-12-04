package com.example.dokumentasip3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Tiga jenis tombol Material 3 dalam satu baris aksi.
 */
@Composable
fun TombolAksi(
    modifier: Modifier = Modifier,
    onSimpan: () -> Unit = {},
    onBatal: () -> Unit = {},
    onBantuan: () -> Unit = {},
) {
    Row(
        modifier = modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Button(onClick = onSimpan) {
            Text("Simpan")
        }
        OutlinedButton(onClick = onBatal) {
            Text("Batal")
        }
        TextButton(onClick = onBantuan) {
            Text("Bantuan")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TombolAksiPreview() {
    MaterialTheme {
        TombolAksi()
    }
}
