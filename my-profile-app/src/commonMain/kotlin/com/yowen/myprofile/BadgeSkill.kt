package com.yowen.myprofile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ===== Composable reusable #3 =====
// BadgeSkill: chip kecil berisi satu keahlian. Latar membulat dibuat dengan
// background(warna, RoundedCornerShape) — sama seperti pola LabelStatus di P3.
@Composable
fun BadgeSkill(nama: String) {
    Text(
        text = nama,
        color = Color.White,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .background(Color(0xFF3F51B5), RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}
