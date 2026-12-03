package com.yowen.myprofile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ===== Composable reusable #1 =====
// KartuProfil: kartu identitas utama. Parameter (nama, nim, prodi, kampus)
// membuat komponen bisa dipakai ulang untuk profil siapa pun.
@Composable
fun KartuProfil(
    nama: String,
    nim: String,
    prodi: String,
    kampus: String,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar bulat: Box + inisial nama (pengganti foto)
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(Color(0xFF8C1515), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    // ambil inisial: huruf pertama tiap kata
                    text = nama.split(" ").map { it.first() }.joinToString(""),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            }

            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(nama, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("NIM: $nim", fontSize = 14.sp)
                Text("$prodi — $kampus", fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}
