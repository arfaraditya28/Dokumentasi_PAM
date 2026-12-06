package com.example.laporkampus.domain

import kotlin.math.pow

data class Koordinat(val lat: Double, val lon: Double)

// Bukan jarak dalam meter, cukup untuk membandingkan gedung mana yang paling dekat
fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
