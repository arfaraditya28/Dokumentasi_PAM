package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(40)) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800) // simulasi kirim ke server
            PenyimpananLaporan.tambah(_uiState.value.judul.trim(), _uiState.value.lokasi.trim())
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
