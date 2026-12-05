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
    // Private: hanya ViewModel yang boleh mengubah
    private val _uiState = MutableStateFlow(FormLaporanUiState())

    // Publik dan hanya-baca untuk layar
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    // update { it.copy(...) }: ganti dengan salinan baru, objek lama tidak diubah
    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) } // batas 40 karakter dijaga di sini

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks) }

    fun kirim() {
        // Pengaman kedua, selain tombol yang nonaktif
        if (!_uiState.value.bisaKirim) return

        // viewModelScope: tetap berjalan saat layar diputar, berhenti saat ViewModel dibersihkan
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800) // Modul 6: diganti panggilan server
            PenyimpananLaporan.tambah(_uiState.value.judul.trim(), _uiState.value.lokasi.trim())
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
