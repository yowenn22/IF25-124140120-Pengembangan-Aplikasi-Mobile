package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarProfil() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Profil", fontSize = 24.sp)
        Text("Yowen Daniel", fontSize = 20.sp)
        Text("NIM: 124140120")
        Text("Prodi: Teknik Informatika — ITERA")
        Text(
            "Riwayat laporan dan pengaturan profil diisi nanti. " +
                "Laporan yang kamu buat tampil di tab Daftar.",
            color = Color.Gray
        )
    }
}
