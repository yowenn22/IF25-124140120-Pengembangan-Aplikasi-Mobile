package com.yowen.myprofile

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ===== Composable reusable #4 =====
// SectionJudul: judul bagian (mis. "Kontak", "Keahlian"). Dipakai berulang
// supaya semua judul section tampil konsisten.
@Composable
fun SectionJudul(teks: String) {
    Text(
        text = teks,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF8C1515),
        modifier = Modifier.padding(top = 20.dp)
    )
}
