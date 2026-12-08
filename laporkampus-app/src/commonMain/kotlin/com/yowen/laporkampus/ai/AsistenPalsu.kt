package com.yowen.laporkampus.ai

import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.delay

// Versi palsu asisten: menjawab dari pola kata kunci di deskripsi, tanpa
// internet. Dipakai saat membuat layar Asisten (Bagian 3 No. 1) dan di unit
// test Pertemuan 10 — logika layar bisa diuji tanpa kunci API dan tanpa
// menunggu jawaban Gemini.
class AsistenPalsu(private val jeda: Long = 800) : Asisten {
    override val nama = "Asisten palsu"

    // Riwayat dipakai test untuk memeriksa apa saja yang sudah dimintakan
    // saran, sama seperti mutableListOf di PemberitahuPalsu (Minggu 8).
    val riwayat = mutableListOf<String>()
    var dipanggil = 0
        private set

    override suspend fun sarankan(laporan: Laporan): Result<SaranLaporan> {
        riwayat += laporan.deskripsi
        dipanggil++
        delay(jeda)
        val kecil = (laporan.judul + " " + laporan.deskripsi).lowercase()
        val kategori = when {
            "wifi" in kecil || "internet" in kecil || "jaringan" in kecil -> "IT / Jaringan"
            "sampah" in kecil || "kotor" in kecil || "bau" in kecil -> "Kebersihan"
            "pencurian" in kecil || "maling" in kecil || "parkir liar" in kecil -> "Keamanan"
            "bocor" in kecil || "rusak" in kecil || "mati" in kecil || "retak" in kecil -> "Fasilitas"
            else -> "Lainnya"
        }
        val urgensi = when {
            "darurat" in kecil || "bahaya" in kecil || "segera" in kecil -> "Darurat"
            "bocor" in kecil || "terkelupas" in kecil -> "Tinggi"
            else -> "Sedang"
        }
        return Result.success(
            SaranLaporan(
                kategori = kategori,
                urgensi = urgensi,
                alasan = "Tebakan dari kata kunci di deskripsi (versi palsu, tanpa AI)."
            )
        )
    }
}
