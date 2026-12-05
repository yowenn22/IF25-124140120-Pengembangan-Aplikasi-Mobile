package com.yowen.laporkampus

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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.yowen.laporkampus.nav.RuteDaftar
import com.yowen.laporkampus.nav.RuteDetail
import com.yowen.laporkampus.nav.RuteForm
import com.yowen.laporkampus.nav.RutePeta
import com.yowen.laporkampus.nav.RuteProfil
import com.yowen.laporkampus.nav.TAB
import com.yowen.laporkampus.nav.pindahTab
import com.yowen.laporkampus.ui.DetailViewModel
import com.yowen.laporkampus.ui.FormLaporanScreen
import com.yowen.laporkampus.ui.LayarDaftar
import com.yowen.laporkampus.ui.LayarDetail
import com.yowen.laporkampus.ui.LayarPeta
import com.yowen.laporkampus.ui.LayarProfil

@Composable
fun App() = MaterialTheme {
    LaporKampusApp()
}

/**
 * Dulu (sebelum Bagian 1): App.kt memakai `when` dengan state String
 * untuk memilih layar. Sekarang `when` itu diganti NavHost — NavController
 * yang menyimpan layar aktif di back stack, bukan variabel lokal.
 */
@Composable
fun LaporKampusApp(nav: NavHostController = rememberNavController()) {
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteDaftar,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteDaftar> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                // Bagian 3: Detail TIDAK menerima Laporan dari Daftar.
                // Daftar hanya mengirim id (Int), Detail memuat datanya
                // sendiri lewat DetailViewModel(id).
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state,
                    kembali = { nav.popBackStack() },
                    ubahStatus = vm::ubahStatus,
                    majuStatus = vm::majuStatus
                )
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { idBaru ->
                        // Setelah simpan, langsung ke Detail laporan baru,
                        // dan Form dibuang dari back stack supaya tombol
                        // Back dari Detail kembali ke Daftar, bukan ke Form.
                        nav.navigate(RuteDetail(idBaru)) {
                            popUpTo<RuteDaftar>()
                            launchSingleTop = true
                        }
                    },
                    kembali = { nav.popBackStack() }
                )
            }
            composable<RutePeta> { LayarPeta() }
            composable<RuteProfil> { LayarProfil() }
        }
    }
}
