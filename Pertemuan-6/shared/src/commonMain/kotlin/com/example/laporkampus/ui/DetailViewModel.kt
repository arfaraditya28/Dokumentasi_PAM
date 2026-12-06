package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.data.Sumber
import com.example.laporkampus.data.pesanUntuk
import com.example.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data class Gagal(val pesan: String) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    private val sumber: Sumber<Laporan>,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
    private var job: Job? = null

    init { muat() }

    fun muat() {
        job?.cancel()
        job = viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            try {
                sumber.pantau(id).collect { _uiState.value = DetailUiState.Ada(it) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
