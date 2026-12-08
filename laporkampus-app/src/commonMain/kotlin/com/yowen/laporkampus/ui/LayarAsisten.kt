package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yowen.laporkampus.ai.SaranLaporan

// Layar Asisten (Bagian 3 No. 1): pengguna menulis draf laporan, menekan
// "Minta saran AI", lalu saran tampil di kartu. Dibuat dengan AsistenPalsu
// lebih dulu supaya layar bisa diuji tanpa internet dan tanpa kunci API.
@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    isiForm: (SaranLaporan) -> Unit
) {
    val state by vm.uiState.collectAsState()
    val judul by vm.judul.collectAsState()
    val lokasi by vm.lokasi.collectAsState()
    val deskripsi by vm.deskripsi.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Asisten LaporKampus (${vm.namaAsisten})")
        Text("Tulis draf laporan, lalu minta AI menebak kategori dan urgensinya. AI hanya menebak — keputusan akhir tetap di kamu.")
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = judul,
            onValueChange = vm::ubahJudul,
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = lokasi,
            onValueChange = vm::ubahLokasi,
            label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = deskripsi,
            onValueChange = vm::ubahDeskripsi,
            label = { Text("Deskripsi laporan") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = vm::minta) { Text("Minta saran AI") }

        Spacer(modifier = Modifier.height(12.dp))
        when (val s = state) {
            AsistenUiState.Kosong -> Text("Belum ada saran. Tulis deskripsi lalu tekan \"Minta saran AI\".")
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.saran,
                onPakai = { vm.pakai(isiForm) },
                onAbaikan = vm::abaikan
            )
            is AsistenUiState.Gagal -> {
                Text("Gagal: ${s.pesan}")
                Button(onClick = vm::minta) { Text("Coba lagi") }
            }
        }
    }
}

// Kartu saran (Bagian 3): menampilkan tebakan kategori, urgensi, dan alasan.
@Composable
fun KartuSaran(
    saran: SaranLaporan,
    onPakai: () -> Unit,
    onAbaikan: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Saran AI")
        Text("Kategori: ${saran.kategori}")
        Text("Urgensi: ${saran.urgensi}")
        Text("Alasan: ${saran.alasan}")
        Button(onClick = onPakai) { Text("Pakai saran ini") }
        Button(onClick = onAbaikan) { Text("Abaikan") }
    }
}

// Contoh pembuatan ViewModel di titik masuk (MainActivity / Main.kt):
//   val asisten = AsistenPalsu()            // awalnya palsu
//   val vm = viewModel { AsistenViewModel(asisten) }
// Ganti SATU BARIS ini untuk memakai Gemini (Bagian 3 No. 2):
//   val asisten = AsistenGemini(BuildConfig.GEMINI_API_KEY)
// Ganti SATU BARIS ini untuk menguji tampilan Gagal (Bagian 3 No. 3):
//   val asisten = AsistenGagal()
