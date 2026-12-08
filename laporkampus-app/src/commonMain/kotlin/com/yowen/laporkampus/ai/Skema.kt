package com.yowen.laporkampus.ai

import kotlinx.serialization.Serializable

// Skema JSON untuk structured output Gemini (Bagian 2 No. 2).
// Bentuknya mengikuti halaman structured output di ai.google.dev:
// type OBJECT dengan properties, tiap field punya type dan description,
// enum membatasi nilai kategori dan urgensi, required mewajibkan semua field.

@Serializable
data class Skema(
    val type: String,
    val description: String? = null,
    val enum: List<String>? = null,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null
)

private fun teks(keterangan: String, pilihan: List<String>? = null) =
    Skema("STRING", keterangan, pilihan)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to teks(
            "kategori laporan",
            listOf("Fasilitas", "Kebersihan", "Keamanan", "IT / Jaringan", "Lainnya")
        ),
        "urgensi" to teks(
            "urgensi laporan",
            listOf("Rendah", "Sedang", "Tinggi", "Darurat")
        ),
        "alasan" to teks("satu kalimat alasan kategori dan urgensi yang dipilih")
    ),
    required = listOf("kategori", "urgensi", "alasan")
)
