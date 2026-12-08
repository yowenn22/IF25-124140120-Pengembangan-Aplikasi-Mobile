package com.yowen.laporkampus.model

/**
 * Satu laporan kerusakan / keluhan di kampus.
 *
 * Analogi dengan TebenganKampus:
 *   Tebengan.pengemudi  -> Laporan.pelapor
 *   Tebengan.asal/tujuan -> Laporan.lokasi (alamat)
 *   StatusTebengan      -> StatusLaporan
 *
 * Minggu 8 Bagian 3: foto adalah PATH berkas foto bukti
 * (mis. .../Pictures/bukti/bukti_20261208_021500.jpg), null kalau
 * laporan tidak punya foto. Foto disimpan sebagai berkas, path-nya
 * disimpan di database (konsisten dengan Minggu 7: foto = berkas,
 * path di DB) — bukan data biner di dalam tabel.
 */
data class Laporan(
    val id: Int,
    val judul: String,
    val kategori: String,
    val lokasi: String,
    val deskripsi: String,
    val pelapor: String,
    val tanggal: String,
    val foto: String? = null,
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
