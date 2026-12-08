package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan

/**
 * Sumber data laporan lewat jaringan (Repository). Layar dan ViewModel
 * hanya kenal class ini, tidak kenal HttpClient langsung — itu gunanya
 * pola Repository: kalau sumbernya ganti (misalnya ke server asli),
 * yang diubah cuma file ini.
 *
 * Nama class ini dipakai di semua file: DaftarViewModel dan
 * FormLaporanViewModel sama-sama memakai SumberLaporanJaringan,
 * tidak ada class kedua untuk hal yang sama.
 */
class SumberLaporanJaringan(
    private val api: LaporanApi = LaporanApi(buatClient())
) : SumberKirim {
    /** GET semua, lalu ubah tiap DTO jadi Laporan. */
    suspend fun semua(): List<Laporan> =
        api.semua().map { it.keLaporan() }

    /** GET satu laporan berdasarkan id. */
    suspend fun ambil(id: Int): Laporan =
        api.ambil(id).keLaporan()

    /**
     * POST laporan baru. Kalau berhasil, pesannya persis
     * "Laporan terkirim" — FormLaporanViewModel membandingkan string
     * ini persis, bukan sekadar sukses HTTP. Kalau gagal (misalnya
     * tidak ada internet), Ktor melempar exception dan fungsi ini
     * tidak mengembalikan apa-apa.
     */
    override suspend fun kirim(baru: Laporan): String {
        api.kirim(baru.keDto())
        return "Laporan terkirim"
    }
}
