package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yowen.laporkampus.data.PenyimpananLaporan

/**
 * Tab Peta — placeholder yang tetap berguna untuk uji Bagian 2.
 *
 * Peta sungguhan (Google Maps / MapCompose) baru di Modul 8, jadi layar ini
 * untuk sekarang menampilkan daftar alamat laporan dalam LazyColumn.
 * Justru ini yang membuat uji restoreState terlihat: scroll daftar ini
 * ke bawah, pindah ke tab lain, lalu kembali — posisi scroll harus kembali
 * ke tempat semula kalau restoreState = true.
 */
@Composable
fun LayarPeta() {
    val semua by PenyimpananLaporan.daftar.collectAsState()
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Peta Laporan", fontSize = 24.sp)
        Text(
            "Peta interaktif menyusul di Modul 8. Untuk sekarang, ini daftar alamat laporan.",
            color = Color.Gray
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(semua, key = { it.id }) { laporan ->
                Text("#${laporan.id} — ${laporan.judul}")
                Text(laporan.lokasi, color = Color.Gray)
            }
        }
    }
}
