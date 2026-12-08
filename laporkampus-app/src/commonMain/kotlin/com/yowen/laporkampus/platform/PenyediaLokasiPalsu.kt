package com.yowen.laporkampus.platform

/**
 * PenyediaLokasiPalsu — versi palsu dari PenyediaLokasi
 * (Minggu 8, Bagian 2 No. 3).
 *
 * Polanya sama seperti PenyediaLokasiPalsu di proyek kelompok:
 * mengembalikan lokasi tetap yang sudah ditentukan (hasil), dan
 * mencatat berapa kali ambil() dipanggil (dipanggil), supaya unit
 * test bisa memeriksa apakah lokasi benar-benar diminta.
 * Kalau hasil = null, berarti lokasi mati / tidak tersedia.
 */
class PenyediaLokasiPalsu(var hasil: Titik? = null) : PenyediaLokasi {

    var dipanggil = 0
        private set

    override suspend fun ambil(): Titik? {
        dipanggil++
        return hasil
    }
}
