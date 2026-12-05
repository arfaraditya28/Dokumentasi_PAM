package com.example.dokumentasi2

import com.example.dokumentasi2.data.SumberLaporanPalsu
import com.example.dokumentasi2.data.ambilLaporan
import com.example.dokumentasi2.data.ambilRiwayat
import com.example.dokumentasi2.data.muatAman
import com.example.dokumentasi2.data.muatDetail
import com.example.dokumentasi2.data.pantauStatus
import com.example.dokumentasi2.model.Laporan
import com.example.dokumentasi2.model.StatusLaporan
import com.example.dokumentasi2.model.adaFoto
import com.example.dokumentasi2.model.label
import com.example.dokumentasi2.model.warna
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LaporKampusTest {

    @Test
    fun b1_modelData() {
        val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
        val b = a.copy(status = StatusLaporan.Diproses("Pak Joko"))
        val c = a.copy(status = StatusLaporan.Ditolak("Bukan kerusakan"))
        println(a == b)
        println(a.status.label())
        println(b.status.label())
        println(c.status.label() + " (" + warna(c.status) + ")")
        assertFalse(a.adaFoto())
        assertFalse(a.copy(fotoUrl = "  ").adaFoto())
        assertTrue(a.copy(fotoUrl = "foto.jpg").adaFoto())
    }

    @Test
    fun b2_asyncBersamaanVsBerurutan() = runBlocking {
        val bersamaan = measureTimeMillis {
            val a = async { ambilLaporan(7) }
            val b = async { ambilRiwayat(7) }
            a.await(); b.await()
        }
        val berurutan = measureTimeMillis {
            ambilLaporan(7)
            ambilRiwayat(7)
        }
        println("Bersamaan: $bersamaan ms")
        println("Berurutan: $berurutan ms")
        assertTrue(bersamaan < berurutan)
    }

    @Test
    fun b2_asyncAwaitSatuBaris() = runBlocking {
        val waktu = measureTimeMillis {
            val laporan = async { ambilLaporan(7) }.await()
            val riwayat = async { ambilRiwayat(7) }.await()
            println("${laporan.judul} $riwayat")
        }
        println("async{}.await() satu baris: $waktu ms")
    }

    @Test
    fun b2_muatDetail() = runBlocking {
        println("muatDetail: ${muatDetail(7).judul}")
    }

    @Test
    fun b3_collectDuaKali() = runBlocking {
        val aliran = pantauStatus(7)
        val waktu = measureTimeMillis {
            aliran.collect { println(it.label()) }
            aliran.collect { println(it.label()) }
        }
        println("Total waktu: $waktu ms")
    }

    @Test
    fun b3_mapLaluFilter() = runBlocking {
        pantauStatus(7)
            .map { it.label() }
            .filter { it != StatusLaporan.Baru.label() }
            .onEach { println("Log: $it") }
            .collect { println("Notifikasi: $it") }
    }

    @Test
    fun b3_pantauSumberPalsu() = runBlocking {
        SumberLaporanPalsu().pantau(7).collect { println("Sumber: ${it.status.label()}") }
    }

    @Test
    fun muatAmanGagal() = runBlocking {
        assertEquals("Gagal memuat laporan #0", muatAman(0))
    }
}
