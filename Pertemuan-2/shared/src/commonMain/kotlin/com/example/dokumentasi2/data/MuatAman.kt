package com.example.dokumentasi2.data

import com.example.dokumentasi2.model.Laporan
import com.example.dokumentasi2.model.label
import com.example.dokumentasi2.model.ringkas
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

val sumber: Sumber<Laporan> = SumberLaporanPalsu()

suspend fun muatAman(id: Int): String =
    try {
        require(id > 0) { "id harus positif" }
        sumber.ambil(id).ringkas()
    } catch (e: CancellationException) {
        throw e // pembatalan jangan ditelan
    } catch (e: Exception) {
        "Gagal memuat laporan #$id"
    }

fun pantauLabel(id: Int): Flow<String> =
    pantauStatus(id)
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
