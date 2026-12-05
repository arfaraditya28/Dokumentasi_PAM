package com.example.laporkampus.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

// Pindah tab tanpa menumpuk back stack
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        // Buang layar di atas Beranda, tapi simpan isinya
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true // tab yang sedang aktif tidak dibuat dobel
        restoreState = true    // isi & posisi gulir tab dipulihkan saat dibuka lagi
    }
}
