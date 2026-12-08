package com.yowen.laporkampus.di

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.yowen.laporkampus.ai.Asisten
import com.yowen.laporkampus.ai.AsistenPalsu
import com.yowen.laporkampus.data.SumberLaporanJaringan
import com.yowen.laporkampus.data.SumberLaporanOffline
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.ui.AsistenViewModel
import com.yowen.laporkampus.ui.DaftarViewModel
import com.yowen.laporkampus.ui.DetailViewModel
import com.yowen.laporkampus.ui.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs

// Modul uji: mengganti dependensi asli dengan versi uji.
// - Database: in-memory (datanya hilang saat driver ditutup), polanya
//   sama seperti LaporanDbUji (Minggu 7).
// - Asisten: AsistenPalsu(0) — jeda 0 supaya test cepat, tanpa internet
//   dan tanpa kunci API.
// - Sumber jaringan: objek biasa (tidak dipakai saat test ini, karena
//   test hanya memeriksa ViewModel bisa dirakit).
// dataModule TIDAK dimuat di test ini — semua yang dibutuhkan uiModule
// disediakan modulUji, persis seperti modulUji kelompok.
val modulUji = module {
    single<LaporKampusDb> {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        LaporKampusDb(driver)
    }
    single { SumberLaporanJaringan() }
    single { SumberLaporanOffline(get(), get()) }
    single<Asisten> { AsistenPalsu(0) }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() {
        // WAJIB: Koin itu global singleton. Tanpa stopKoin(), modul uji
        // ini tetap terpasang dan test berikutnya (atau test di berkas
        // lain) akan memakai database in-memory dan AsistenPalsu ini —
        // atau startKoin berikutnya malah crash karena Koin sudah jalan.
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun semuaViewModelDirakitKoin() {
        assertIs<DaftarViewModel>(get<DaftarViewModel>())
        assertFalse(get<FormLaporanViewModel>().uiState.value.bisaSimpan)
        assertEquals("Asisten palsu", get<AsistenViewModel>().namaAsisten)
        assertIs<DetailViewModel>(get<DetailViewModel> { parametersOf(7) })
    }

    @Test
    fun asistenDiTestAdalahPalsu() {
        assertIs<AsistenPalsu>(get<Asisten>())
        assertEquals("Asisten palsu", get<AsistenViewModel>().namaAsisten)
    }
}
