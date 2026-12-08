package com.yowen.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.yowen.laporkampus.data.DriverFactory
import com.yowen.laporkampus.di.modulPlatform
import com.yowen.laporkampus.data.buatDatabase
import com.yowen.laporkampus.data.seedJikaKosong

// Minggu 7: database dibuat sekali di sini (polanya sama seperti
// main.kt di P7), lalu diteruskan ke App(db). Driver desktop memakai
// berkas ~/.laporkampus/laporkampus.db, jadi data bertahan lintas
// restart — beda dengan P7 yang pakai IN_MEMORY.
fun main() = application {
    val driverFactory = DriverFactory()
    buatDatabase(driverFactory.createDriver()).seedJikaKosong()
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus — Yowen Daniel",
    ) {
        App(modulPlatform(driverFactory, System.getenv("GEMINI_API_KEY").orEmpty()))
    }
}
