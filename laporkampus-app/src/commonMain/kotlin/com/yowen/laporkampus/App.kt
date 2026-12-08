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
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.yowen.laporkampus.di.dataModule
import com.yowen.laporkampus.di.modulPlatform
import com.yowen.laporkampus.di.uiModule
import com.yowen.laporkampus.nav.RuteAsisten
import com.yowen.laporkampus.nav.RuteDaftar
import com.yowen.laporkampus.nav.RuteDetail
import com.yowen.laporkampus.nav.RuteForm
import com.yowen.laporkampus.nav.RutePeta
import com.yowen.laporkampus.nav.RuteProfil
import com.yowen.laporkampus.nav.TAB
import com.yowen.laporkampus.nav.pindahTab
import com.yowen.laporkampus.ui.AsistenViewModel
import com.yowen.laporkampus.ui.DetailViewModel
import com.yowen.laporkampus.ui.FormLaporanScreen
import com.yowen.laporkampus.ui.LayarAsisten
import com.yowen.laporkampus.ui.LayarDaftar
import com.yowen.laporkampus.ui.LayarDetail
import com.yowen.laporkampus.ui.LayarPeta
import com.yowen.laporkampus.ui.LayarProfil
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf

// App sekarang menerima modul platform, bukan database.
// Database dibuat Koin dari DriverFactory di dalam dataModule.
@Composable
fun App(modulPlatform: Module) = MaterialTheme {
    KoinApplication(application = { modules(dataModule, uiModule, modulPlatform) }) {
        LaporKampusApp()
    }
}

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
                val id = entry.toRoute<RuteDetail>().id
                val vm = koinViewModel<DetailViewModel> { parametersOf(id) }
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
                        nav.navigate(RuteDetail(idBaru)) {
                            popUpTo<RuteDaftar>()
                            launchSingleTop = true
                        }
                    },
                    kembali = { nav.popBackStack() },
                    bukaAsisten = { nav.navigate(RuteAsisten) }
                )
            }
            composable<RuteAsisten> {
                val vm = koinViewModel<AsistenViewModel>()
                // "Pakai saran" untuk sekarang hanya kembali — pengisian
                // otomatis form dari saran (termasuk kolom urgensi yang
                // belum ada di form) adalah tindak lanjut, bukan Bagian 3.
                LayarAsisten(vm = vm, isiForm = { nav.popBackStack() })
            }
            composable<RutePeta> { LayarPeta() }
            composable<RuteProfil> { LayarProfil() }
        }
    }
}
