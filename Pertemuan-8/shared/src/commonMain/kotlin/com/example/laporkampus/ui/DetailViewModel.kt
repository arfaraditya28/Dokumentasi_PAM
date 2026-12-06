package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.SumberLaporanOffline
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.model.label
import com.example.laporkampus.platform.Pemberitahu
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    sumber: SumberLaporanOffline,
    private val pemberitahu: Pemberitahu,
) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        .map { laporan ->
            if (laporan == null) DetailUiState.Gagal("Laporan tidak ditemukan.")
            else DetailUiState.Ada(laporan)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)

    init {
        // Kabari hanya saat status berubah, bukan saat layar pertama kali dibuka
        viewModelScope.launch {
            sumber.pantau(id)
                .filterNotNull()
                .map { it.status }
                .distinctUntilChanged()
                .drop(1)
                .collect { kabari(it.label()) }
        }
    }

    fun kabari(status: String) = pemberitahu.tampilkan("Laporan #$id", status)
}
