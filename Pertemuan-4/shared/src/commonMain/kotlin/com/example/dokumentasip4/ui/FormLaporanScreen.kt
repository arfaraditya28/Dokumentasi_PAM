package com.example.dokumentasip4.ui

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel {
        FormLaporanViewModel()
    }
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks(
            label = "Judul",
            value = state.judul,
            onValueChange = vm::ubahJudul
        )

        KolomTeks(
            label = "Lokasi",
            value = state.lokasi,
            onValueChange = vm::ubahLokasi
        )

        KolomTeks(
            label = "Deskripsi",
            value = state.deskripsi,
            onValueChange = vm::ubahDeskripsi
        )

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim
        ) {
            Text(
                if (state.sedangMengirim) "Mengirim..."
                else "Kirim"
            )
        }

        state.pesan?.let {
            Text(it)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FormLaporanScreenPreview() {
    MaterialTheme {
        FormLaporanScreen(vm = FormLaporanViewModel())
    }
}