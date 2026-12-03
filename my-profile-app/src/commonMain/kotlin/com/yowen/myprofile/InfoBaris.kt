package com.yowen.myprofile

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

// ===== Composable reusable #2 =====
// InfoBaris: satu baris kontak (ikon + teks). Ikon dikirim sebagai parameter
// (ImageVector) supaya baris yang sama bisa dipakai untuk email, telepon,
// lokasi, dll. — prinsip "parameter membuat komponen bisa dipakai ulang".
@Composable
fun InfoBaris(ikon: ImageVector, deskripsi: String, teks: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = deskripsi, // aksesibilitas untuk screen reader
            tint = Color(0xFF8C1515)
        )
        Text(
            text = teks,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}
