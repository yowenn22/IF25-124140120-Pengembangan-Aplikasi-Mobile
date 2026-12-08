package com.yowen.laporkampus.di

import com.yowen.laporkampus.ai.Asisten
import com.yowen.laporkampus.ai.AsistenGemini
import com.yowen.laporkampus.ai.AsistenPalsu
import com.yowen.laporkampus.data.DriverFactory
import com.yowen.laporkampus.data.LaporanApi
import com.yowen.laporkampus.data.SumberLaporanJaringan
import com.yowen.laporkampus.data.SumberLaporanOffline
import com.yowen.laporkampus.data.buatClient
import com.yowen.laporkampus.data.buatDatabase
import com.yowen.laporkampus.ui.AsistenViewModel
import com.yowen.laporkampus.ui.DaftarViewModel
import com.yowen.laporkampus.ui.DetailViewModel
import com.yowen.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// Modul data: objek yang dibuat SEKALI dan dipakai bersama (single).
// Polanya sama seperti dataModule kelompok (di/ModulAplikasi.kt).
val dataModule = module {
    // Database dari DriverFactory (modul platform) — satu database
    // untuk semua layar.
    single { buatDatabase(get<DriverFactory>().createDriver()) }
    // HttpClient Ktor (Minggu 6).
    single { buatClient() }
    // Sumber jaringan (Minggu 6): dipakai SumberLaporanOffline saat
    // segarkan() dan FormLaporanViewModel saat simpan(). Dibuat dari
    // HttpClient single di atas (bukan buatClient() baru), supaya
    // seluruh aplikasi berbagi satu client.
    single { SumberLaporanJaringan(LaporanApi(get())) }
    // Sumber offline-first (Minggu 7): baca database, segarkan dari
    // jaringan. Dipakai DaftarViewModel.
    single { SumberLaporanOffline(get(), get()) }
}

// Modul UI: ViewModel dibuat BARU tiap layar memintanya (factory,
// bukan single) — itu arti viewModel { } di Koin.
val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormLaporanViewModel(get(), get<SumberLaporanJaringan>()) }
    viewModel { AsistenViewModel(get()) }
    // Detail butuh parameter id — dikirim dari layar dengan
    // parametersOf(id), lihat App.kt.
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
}

// Pilih asisten berdasarkan kunci (polanya sama seperti pilihAsisten
// di App.kt kelompok): tanpa kunci, pakai versi palsu (tanpa internet);
// dengan kunci, pakai Gemini sungguhan.
fun pilihAsisten(kunci: String): Asisten =
    if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci)

// Modul platform: objek yang cuma bisa dibuat di tiap platform —
// DriverFactory butuh Context di Android dan berkas di desktop,
// kunci Gemini dibaca dari BuildConfig (Android) atau variabel
// lingkungan (desktop). Modul ini dibuat di MainActivity / Main.kt
// lalu diteruskan ke App(modulPlatform).
fun modulPlatform(driverFactory: DriverFactory, kunciGemini: String = "") = module {
    single { driverFactory }
    single<Asisten> { pilihAsisten(kunciGemini) }
}
