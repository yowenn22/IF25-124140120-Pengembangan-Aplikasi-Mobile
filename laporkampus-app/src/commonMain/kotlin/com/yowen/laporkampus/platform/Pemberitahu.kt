package com.yowen.laporkampus.platform

/**
 * Pemberitahu — interface notifikasi untuk LaporKampus (Minggu 8, Bagian 2 No. 2).
 *
 * Dipakai untuk pesan yang harus sampai ke pelapor, misalnya
 * "Laporan terkirim" setelah form berhasil kirim. Interface-nya
 * ditulis di commonMain supaya ViewModel di commonMain bisa memakainya
 * tanpa tahu platform apa yang sedang jalan.
 *
 * Versi aslinya (misal Toast di Android) dibuat per platform nanti;
 * untuk unit test (Pertemuan 10) dipakai PemberitahuPalsu.
 */
interface Pemberitahu {
    fun beriTahu(pesan: String)
}
