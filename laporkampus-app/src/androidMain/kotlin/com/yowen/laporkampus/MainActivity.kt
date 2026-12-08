package com.yowen.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.yowen.laporkampus.data.DriverFactory
import com.yowen.laporkampus.di.modulPlatform
import com.yowen.laporkampus.data.buatDatabase
import com.yowen.laporkampus.data.seedJikaKosong

// Minggu 7: database dibuat sekali di sini (polanya sama seperti
// MainActivity di P7), lalu diteruskan ke App(db). seedJikaKosong()
// mengisi 10 laporan contoh kalau database masih kosong.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Database dibuat Koin (dataModule) dari DriverFactory ini.
        val driverFactory = DriverFactory(this)
        buatDatabase(driverFactory.createDriver()).seedJikaKosong()
        setContent {
            // BuildConfig.GEMINI_API_KEY belum ditambahkan — pakai "" dulu.
            App(modulPlatform(driverFactory, ""))
        }
    }
}
