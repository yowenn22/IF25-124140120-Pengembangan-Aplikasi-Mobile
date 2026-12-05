package com.yowen.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yowen.laporkampus.model.StatusLaporan
import com.yowen.laporkampus.model.label

@Composable
fun LabelStatus(status: StatusLaporan) {
    val (teks, warna) = when (status) {
        StatusLaporan.Baru -> "Baru" to Color(0xFFF6EDCF)
        StatusLaporan.Diproses -> "Diproses" to Color(0xFFDCE9F6)
        StatusLaporan.Selesai -> "Selesai" to Color(0xFFDCEFD6)
    }
    Text(
        text = teks,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
