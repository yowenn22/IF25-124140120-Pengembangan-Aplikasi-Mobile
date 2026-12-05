package com.yowen.laporkampus.model

/**
 * Satu laporan kerusakan / keluhan di kampus.
 *
 * Analogi dengan TebenganKampus:
 *   Tebengan.pengemudi  -> Laporan.pelapor
 *   Tebengan.asal/tujuan -> Laporan.lokasi (alamat)
 *   StatusTebengan      -> StatusLaporan
 */
data class Laporan(
    val id: Int,
    val judul: String,
    val kategori: String,
    val lokasi: String,
    val deskripsi: String,
    val pelapor: String,
    val tanggal: String,
    val status: StatusLaporan = StatusLaporan.Baru
)

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data object Diproses : StatusLaporan()
    data object Selesai : StatusLaporan()
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
}

/** Status berikutnya, atau null kalau sudah Selesai. */
fun StatusLaporan.berikutnya(): StatusLaporan? = when (this) {
    StatusLaporan.Baru -> StatusLaporan.Diproses
    StatusLaporan.Diproses -> StatusLaporan.Selesai
    StatusLaporan.Selesai -> null
}

fun Laporan.ringkas(): String = "#$id $judul — $lokasi (${status.label()})"
