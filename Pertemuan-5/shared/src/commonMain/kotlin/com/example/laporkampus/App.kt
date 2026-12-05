package com.example.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.laporkampus.nav.RuteAsisten
import com.example.laporkampus.nav.RuteBeranda
import com.example.laporkampus.nav.RuteDetail
import com.example.laporkampus.nav.RuteForm
import com.example.laporkampus.nav.RuteProfil
import com.example.laporkampus.nav.TAB
import com.example.laporkampus.nav.pindahTab
import com.example.laporkampus.ui.DetailViewModel
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.LayarDaftar
import com.example.laporkampus.ui.LayarDetail

@Composable
@Preview
fun App() = MaterialTheme {
    val nav = rememberNavController()

    Scaffold(bottomBar = {
        NavigationBar {
            // Dipakai untuk menandai tab yang sedang aktif
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) },
                )
            }
        }
    }) { padding ->
        // Layar tidak menerima nav, hanya lambda. Yang memutuskan pindah ke mana adalah App.kt
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                )
            }
            composable<RuteDetail> { entry ->
                // Yang dikirim hanya id, data dimuat sendiri oleh DetailViewModel
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state = state,
                    kembali = { nav.popBackStack() },
                    ubahStatus = vm::proses,
                )
            }
            composable<RuteForm> {
                FormLaporanScreen(selesai = { nav.popBackStack() })
            }
            composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
