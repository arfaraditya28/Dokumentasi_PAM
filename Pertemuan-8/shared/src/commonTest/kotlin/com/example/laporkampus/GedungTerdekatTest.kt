package com.example.laporkampus

import com.example.laporkampus.domain.Koordinat
import com.example.laporkampus.domain.gedungTerdekat
import com.example.laporkampus.platform.PemberitahuPalsu
import kotlin.test.Test
import kotlin.test.assertEquals

class GedungTerdekatTest {
    private val gedung = mapOf(
        "GKU 1" to Koordinat(1.0, 1.0),
        "GKU 2" to Koordinat(1.0, 3.0),
        "Labtek 1" to Koordinat(4.0, 1.0),
    )

    @Test
    fun tigaGedung_GKU2PalingDekat() {
        // GKU 1 = 2,0 ; GKU 2 = 0,4 ; Labtek 1 = 9,8
        assertEquals("GKU 2", gedungTerdekat(Koordinat(1.2, 2.4), gedung))
    }

    @Test
    fun gedungKeempat_lebihDekat() {
        // Gedung 4 = 0,04 + 0,01 = 0,05, lebih kecil dari GKU 2
        val empat = gedung + ("Gedung 4" to Koordinat(1.0, 2.5))
        assertEquals("Gedung 4", gedungTerdekat(Koordinat(1.2, 2.4), empat))
    }

    @Test
    fun pemberitahuPalsu_menyimpanPesan() {
        val palsu = PemberitahuPalsu()
        palsu.tampilkan("Laporan #7", "Diproses")
        palsu.tampilkan("Laporan #8", "Selesai")
        assertEquals(listOf("Laporan #7: Diproses", "Laporan #8: Selesai"), palsu.daftarPesan)
    }
}
