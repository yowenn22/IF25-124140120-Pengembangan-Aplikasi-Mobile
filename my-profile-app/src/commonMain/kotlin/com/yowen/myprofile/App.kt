package com.yowen.myprofile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Layar utama My Profile App. Menyusun ulang composable-composable reusable:
// KartuProfil, SectionJudul, InfoBaris, BadgeSkill.

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                // ---- Identitas (data profil: Yowen Daniel) ----
                KartuProfil(
                    nama = "Yowen Daniel",
                    nim = "124140120",
                    prodi = "Teknik Informatika",
                    kampus = "ITERA"
                )

                // ---- Tentang ----
                SectionJudul("Tentang Saya")
                Text(
                    text = "Mahasiswa Teknik Informatika ITERA yang tertarik pada " +
                        "pengembangan aplikasi mobile, khususnya Kotlin dan " +
                        "Compose Multiplatform.",
                    modifier = Modifier.padding(top = 8.dp)
                )

                // ---- Kontak ----
                SectionJudul("Kontak")
                InfoBaris(
                    ikon = Icons.Default.Email,
                    deskripsi = "Email",
                    teks = "yowen.124140120@student.itera.ac.id"
                )
                InfoBaris(
                    ikon = Icons.Default.Call,
                    deskripsi = "Telepon",
                    teks = "+62 812-3456-7890"
                )
                InfoBaris(
                    ikon = Icons.Default.LocationOn,
                    deskripsi = "Lokasi",
                    teks = "Lampung Selatan, Indonesia"
                )

                HorizontalDivider(modifier = Modifier.padding(top = 20.dp))

                // ---- Keahlian (FlowRow: chip otomatis pindah baris) ----
                SectionJudul("Keahlian")
                FlowRow(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BadgeSkill("Kotlin")
                    BadgeSkill("Compose Multiplatform")
                    BadgeSkill("Android")
                    BadgeSkill("Git & GitHub")
                    BadgeSkill("C++")
                }

                // ---- Platform ----
                Text(
                    text = "Berjalan di: ${getPlatformName()}",
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 24.dp)
                )
            }
        }
    }
}
