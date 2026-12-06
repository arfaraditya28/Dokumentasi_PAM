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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.laporkampus.ai.AsistenLaporan
import com.example.laporkampus.ai.SaranLaporan
import com.example.laporkampus.data.DriverFactory
import com.example.laporkampus.data.LaporanApi
import com.example.laporkampus.data.SumberLaporanOffline
import com.example.laporkampus.data.buatClient
import com.example.laporkampus.data.buatDatabase
import com.example.laporkampus.nav.RuteAsisten
import com.example.laporkampus.nav.RuteBeranda
import com.example.laporkampus.nav.RuteDetail
import com.example.laporkampus.nav.RuteForm
import com.example.laporkampus.nav.RuteProfil
import com.example.laporkampus.nav.TAB
import com.example.laporkampus.nav.pindahTab
import com.example.laporkampus.platform.Pemberitahu
import com.example.laporkampus.ui.AsistenViewModel
import com.example.laporkampus.ui.DaftarScreen
import com.example.laporkampus.ui.DaftarViewModel
import com.example.laporkampus.ui.DetailViewModel
import com.example.laporkampus.ui.FormLaporanScreen
import com.example.laporkampus.ui.FormLaporanViewModel
import com.example.laporkampus.ui.LayarAsisten
import com.example.laporkampus.ui.LayarDetail

@Composable
fun App(
    driverFactory: DriverFactory,
    pemberitahu: Pemberitahu,
    asisten: AsistenLaporan,
) = MaterialTheme {
    val sumber = remember {
        SumberLaporanOffline(buatDatabase(driverFactory), LaporanApi(buatClient()))
    }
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
                    bukaForm = { nav.navigate(RuteForm()) },
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber, pemberitahu) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state = state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> { entry ->
                val rute = entry.toRoute<RuteForm>()
                val saran = rute.kategori?.let {
                    SaranLaporan(it, rute.gedung.orEmpty(), rute.urgensi.orEmpty())
                }
                FormLaporanScreen(
                    vm = viewModel { FormLaporanViewModel(sumber, saran) },
                    selesai = { nav.popBackStack() },
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(asisten) },
                    // Pakai hanya mengisi form, laporan baru terkirim saat pelapor menekan Kirim.
                    // Form dibuka di atas Beranda supaya tab Asisten tidak ikut menyimpan layar form
                    pakai = { s ->
                        nav.navigate(RuteForm(s.kategori, s.gedung, s.urgensi)) {
                            popUpTo(RuteBeranda)
                        }
                    },
                )
            }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
