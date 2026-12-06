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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.laporkampus.data.LaporanApi
import com.example.laporkampus.data.Sumber
import com.example.laporkampus.data.SumberLaporanJaringan
import com.example.laporkampus.data.buatClient
import com.example.laporkampus.model.Laporan
import com.example.laporkampus.nav.RuteAsisten
import com.example.laporkampus.nav.RuteBeranda
import com.example.laporkampus.nav.RuteDetail
import com.example.laporkampus.nav.RuteForm
import com.example.laporkampus.nav.RuteProfil
import com.example.laporkampus.nav.TAB
import com.example.laporkampus.nav.pindahTab
import com.example.laporkampus.ui.DaftarScreen
import com.example.laporkampus.ui.DaftarViewModel
import com.example.laporkampus.ui.DetailViewModel
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.FormLaporanViewModel
import com.example.laporkampus.ui.LayarDetail

@Composable
@Preview
fun App() = MaterialTheme {
    // Ganti dengan SumberLaporanPalsu() kalau server belum siap
    val sumber: Sumber<Laporan> = remember { SumberLaporanJaringan(LaporanApi(buatClient())) }
    val nav = rememberNavController()

    Scaffold(bottomBar = {
        NavigationBar {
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
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> {
                val vm = viewModel { DaftarViewModel(sumber) }
                DaftarScreen(
                    vm = vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state = state, kembali = { nav.popBackStack() }, cobaLagi = vm::muat)
            }
            composable<RuteForm> {
                // Daftar di Beranda dimuat ulang setelah laporan terkirim
                val beranda = remember(it) { nav.getBackStackEntry<RuteBeranda>() }
                val daftarVm = viewModel(viewModelStoreOwner = beranda) { DaftarViewModel(sumber) }
                FormLaporanScreen(
                    vm = viewModel { FormLaporanViewModel(sumber) },
                    selesai = {
                        daftarVm.muat()
                        nav.popBackStack()
                    },
                )
            }
            composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
