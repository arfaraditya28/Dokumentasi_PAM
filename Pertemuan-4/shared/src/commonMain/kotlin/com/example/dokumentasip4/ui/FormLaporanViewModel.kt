package com.example.dokumentasip4.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update {
            it.copy(judul = teks.take(40))
        }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update {
            it.copy(lokasi = teks)
        }
    }

    fun ubahDeskripsi(teks: String) {
        _uiState.update {
            it.copy(deskripsi = teks)
        }
    }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(sedangMengirim = true)
            }

            delay(800)

            _uiState.value = FormLaporanUiState(
                pesan = "Laporan terkirim"
            )
        }
    }
}