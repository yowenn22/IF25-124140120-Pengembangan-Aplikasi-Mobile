package com.yowen.myprofile

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// ===== Tugas Praktikum Minggu 4: My Profile App (MVVM + dark mode) =====
// App membaca state dari ProfileViewModel (collectAsState), memilih tema
// (light/dark), lalu menampilkan layar profil atau form edit.

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun App(vm: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by vm.uiState.collectAsState()

    // Bonus +10%: transisi tema yang mulus (fade antara light & dark).
    AnimatedContent(
        targetState = state.modeGelap,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "tema"
    ) { gelap ->
        MaterialTheme(
            colorScheme = if (gelap) darkColorScheme() else lightColorScheme()
        ) {
            // Warna ikon status bar/navigation bar mengikuti tema aplikasi.
            SystemBarAppearance(darkTheme = gelap)

            Surface(modifier = Modifier.fillMaxSize()) {
                // Edge-to-edge (default di Android 15+): beri jarak aman dari
                // status bar dan navigation bar supaya konten tidak tertutup
                // sistem — misalnya Switch dark mode di pojok atas.
                Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
                    if (state.sedangEdit) {
                        ProfilEditScreen(
                            draft = state.draft,
                            onUbahNama = vm::ubahDraftNama,
                            onUbahNim = vm::ubahDraftNim,
                            onUbahProdi = vm::ubahDraftProdi,
                            onUbahEmail = vm::ubahDraftEmail,
                            onUbahTelepon = vm::ubahDraftTelepon,
                            onUbahLokasi = vm::ubahDraftLokasi,
                            onSimpan = vm::simpan,
                            onBatal = vm::batal
                        )
                    } else {
                        ProfilScreen(
                            state = state,
                            onEdit = vm::mulaiEdit,
                            onUbahModeGelap = vm::ubahModeGelap
                        )
                    }
                }
            }
        }
    }
}

// Layar profil (mode tampil). Semua data dibaca dari state (state turun),
// aksi (Edit / toggle dark mode) dilaporkan naik lewat callback (event naik).
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProfilScreen(
    state: ProfileUiState,
    onEdit: () -> Unit,
    onUbahModeGelap: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // ---- Dark mode toggle (state di ViewModel) ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Dark Mode", style = MaterialTheme.typography.bodyMedium)
            Switch(
                checked = state.modeGelap,
                onCheckedChange = onUbahModeGelap
            )
        }

        // ---- Identitas ----
        KartuProfil(
            nama = state.nama,
            nim = state.nim,
            prodi = state.prodi,
            kampus = state.kampus
        )

        // ---- Tentang ----
        SectionJudul("Tentang Saya")
        Text(text = state.tentang, modifier = Modifier.padding(top = 8.dp))

        // ---- Kontak ----
        SectionJudul("Kontak")
        InfoBaris(ikon = Icons.Default.Email, deskripsi = "Email", teks = state.email)
        InfoBaris(ikon = Icons.Default.Call, deskripsi = "Telepon", teks = state.telepon)
        InfoBaris(ikon = Icons.Default.LocationOn, deskripsi = "Lokasi", teks = state.lokasi)

        HorizontalDivider(modifier = Modifier.padding(top = 20.dp))

        // ---- Keahlian ----
        SectionJudul("Keahlian")
        FlowRow(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            state.keahlian.forEach { BadgeSkill(it) }
        }

        // ---- Edit + platform ----
        Button(
            onClick = onEdit,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Edit Profil")
        }
        Text(
            text = "Berjalan di: ${getPlatformName()}",
            color = Color.Gray,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}
