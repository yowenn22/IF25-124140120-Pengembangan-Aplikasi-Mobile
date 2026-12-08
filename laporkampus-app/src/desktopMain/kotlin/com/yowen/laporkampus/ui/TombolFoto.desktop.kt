package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

/**
 * Tombol "Ambil foto bukti", implementasi Desktop (Minggu 8 Bagian 3).
 *
 * Desktop tidak punya kamera dan tidak punya model runtime permission
 * seperti Android — polanya sama seperti stub di Hands-on P8, di mana
 * Latihan 2 selalu menunjukkan izin "DIBERIKAN" di desktop. Jadi di
 * sini tombolnya dinonaktifkan dan dijelaskan kenapa: foto bukti
 * hanya bisa diambil di Android (emulator / HP asli).
 */
@Composable
actual fun TombolFoto(
    fotoSaatIni: String?,
    onFotoDiambil: (String) -> Unit,
    onFotoDihapus: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {}, enabled = false) {
            Text("Ambil foto bukti")
        }
        Text("Foto bukti hanya tersedia di Android.")
        fotoSaatIni?.let { path ->
            Text("Foto tersimpan: ${path.substringAfterLast("/")}")
        }
    }
}
