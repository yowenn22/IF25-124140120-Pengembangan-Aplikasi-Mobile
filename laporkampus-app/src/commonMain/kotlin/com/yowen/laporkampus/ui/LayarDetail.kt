package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yowen.laporkampus.model.StatusLaporan
import com.yowen.laporkampus.model.berikutnya
import com.yowen.laporkampus.model.label

@Composable
fun LayarDetail(
    state: DetailUiState,
    kembali: () -> Unit,
    ubahStatus: (StatusLaporan) -> Unit = {},
    majuStatus: () -> Unit = {}
) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> {
                Text("Laporan tidak ditemukan", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Tidak ada laporan dengan id itu. Mungkin laporan sudah dihapus " +
                        "atau id-nya salah ketik.",
                    color = Color.Gray
                )
            }
            is DetailUiState.Ada -> {
                val l = state.laporan
                val lanjut = l.status.berikutnya()
                Text("Laporan #${l.id}", color = Color.Gray)
                Text(l.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                LabelStatus(l.status)
                Text("Status: ${l.status.label()}")
                Text("Kategori: ${l.kategori}")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Place, contentDescription = "Lokasi")
                    Text(" ${l.lokasi}")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = "Pelapor")
                    Text(" ${l.pelapor}")
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DateRange, contentDescription = "Tanggal")
                    Text(" ${l.tanggal}")
                }
                Text("Deskripsi: ${l.deskripsi}")
                // Minggu 8 Bagian 3: tampilkan nama berkas foto bukti
                // kalau laporan ini punya foto. Yang ditampilkan cuma
                // nama berkasnya — menampilkan gambarnya langsung butuh
                // pustaka pemuat gambar (misalnya Coil) dan itu di luar
                // tugas minggu ini. Path lengkapnya tersimpan di database.
                l.foto?.let { path ->
                    Text("Foto bukti: ${path.substringAfterLast("/")}")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = majuStatus,
                        enabled = lanjut != null
                    ) {
                        Text(
                            if (lanjut == null) "Sudah selesai"
                            else "Tandai ${lanjut.label()}"
                        )
                    }
                    OutlinedButton(
                        onClick = { ubahStatus(StatusLaporan.Baru) },
                        enabled = l.status != StatusLaporan.Baru
                    ) {
                        Text("Kembalikan ke Baru")
                    }
                }
            }
        }
    }
}
