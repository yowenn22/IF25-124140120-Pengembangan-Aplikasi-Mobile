package com.yowen.laporkampus.ai

import kotlinx.serialization.Serializable

// Saran dari AI untuk satu laporan: tebak kategori dan urgensi, plus alasan
// singkat. Ini BUKAN keputusan final — pelapor tetap memeriksa dan boleh
// mengubah kategori dan urgensi di form sebelum laporan dikirim.
@Serializable
data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val alasan: String = ""
)
