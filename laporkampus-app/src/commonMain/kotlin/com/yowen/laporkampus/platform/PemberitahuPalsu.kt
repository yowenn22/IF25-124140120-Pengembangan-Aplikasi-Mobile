package com.yowen.laporkampus.platform

/**
 * PemberitahuPalsu — versi palsu dari Pemberitahu (Minggu 8, Bagian 2 No. 2).
 *
 * Tidak menampilkan apa-apa ke layar. Setiap pesan yang masuk disimpan
 * ke mutableListOf<String>(), supaya di unit test (Pertemuan 10) kita
 * bisa memeriksa pesan apa saja yang sudah dikirim, berapa kali, dan
 * dalam urutan apa — tanpa perlu Toast atau perangkat sungguhan.
 */
class PemberitahuPalsu : Pemberitahu {

    private val _pesan = mutableListOf<String>()

    /** Semua pesan yang sudah disimpan, sesuai urutan masuknya. */
    val semuaPesan: List<String>
        get() = _pesan.toList()

    /** Jumlah pesan yang sudah disimpan. */
    val jumlahPesan: Int
        get() = _pesan.size

    override fun beriTahu(pesan: String) {
        _pesan.add(pesan)
    }

    /** Kosongkan daftar pesan (dipakai antar uji). */
    fun bersihkan() {
        _pesan.clear()
    }
}
