package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.ai.AsistenLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel hanya mengenal AsistenLaporan, tidak tahu Gemini, Ktor, atau kunci API
class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui = _ui.asStateFlow()

    fun minta(deskripsi: String) {
        // Cegah tombol ditekan berulang memakai kuota dua kali
        if (_ui.value == AsistenUiState.Memuat || deskripsi.isBlank()) return
        viewModelScope.launch {
            _ui.value = AsistenUiState.Memuat
            _ui.value = asisten.sarankan(deskripsi.trim()).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = {
                    println("Asisten gagal: $it") // detail untuk developer, pengguna cukup pesan singkat
                    AsistenUiState.Gagal("Saran AI belum bisa dibuat. Isi form secara manual.")
                },
            )
        }
    }

    fun abaikan() {
        _ui.value = AsistenUiState.Kosong
    }
}
