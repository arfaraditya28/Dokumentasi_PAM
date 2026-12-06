package com.example.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.laporkampus.ai.SaranLaporan
import com.example.laporkampus.ai.URGENSI
import com.example.laporkampus.data.DrafLaporan
import com.example.laporkampus.data.SumberLaporanOffline
import com.example.laporkampus.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: SumberLaporanOffline,
    private val saran: SaranLaporan? = null,
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            // Isi form dengan draf lama (kalau ada)
            sumber.ambilDraf()?.let { d ->
                _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi, prioritas = d.prioritas) }
            }
            // Saran AI dipasang setelah draf, tetap bisa diubah sebelum pelapor menekan Kirim
            saran?.let { pakaiSaran(it) }

            // Simpan draf otomatis setelah berhenti mengetik 500 ms
            _uiState
                .map { DrafLaporan(it.judul, it.lokasi, it.prioritas) }
                .distinctUntilChanged()
                .drop(1)
                .debounce(500)
                .collect { draf ->
                    if (draf.judul.isBlank() && draf.lokasi.isBlank()) sumber.hapusDraf()
                    else sumber.simpanDraf(draf)
                }
        }
    }

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahPrioritas(nilai: Int) = _uiState.update { it.copy(prioritas = nilai) }
    fun ubahKategori(nilai: String) = _uiState.update { it.copy(kategori = nilai) }

    private fun pakaiSaran(s: SaranLaporan) {
        ubahKategori(s.kategori)
        if (s.gedung != "Tidak disebut") ubahLokasi(s.gedung)
        // Urutan URGENSI sama dengan prioritas 1 = Rendah sampai 3 = Tinggi
        URGENSI.indexOf(s.urgensi).takeIf { it >= 0 }?.let { ubahPrioritas(it + 1) }
    }

    // null (izin ditolak / batal) tidak menghapus foto yang sudah ada
    fun lampirkanFoto(data: ByteArray?) {
        if (data != null) _uiState.update { it.copy(foto = data) }
    }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)
            _uiState.value = try {
                sumber.kirim(s.judul.trim(), s.lokasi.trim())
                FormLaporanUiState(pesan = PESAN_TERKIRIM)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(pesan = "Gagal kirim, tersimpan sebagai draf. ${pesanUntuk(e)}")
            }
        }
    }
}
