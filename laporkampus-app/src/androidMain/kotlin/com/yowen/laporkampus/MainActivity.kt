package com.yowen.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.yowen.laporkampus.data.DriverFactory
import com.yowen.laporkampus.data.buatDatabase
import com.yowen.laporkampus.data.seedJikaKosong

// Minggu 7: database dibuat sekali di sini (polanya sama seperti
// MainActivity di P7), lalu diteruskan ke App(db). seedJikaKosong()
// mengisi 10 laporan contoh kalau database masih kosong.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = buatDatabase(DriverFactory(this).createDriver())
        db.seedJikaKosong()
        setContent {
            App(db)
        }
    }
}
