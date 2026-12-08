package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Fake sumber data laporan untuk test (Bagian 2 No. 1), pengganti
// SumberLaporanOffline. Polanya sama seperti SumberTebenganUji di proyek
// kelompok: isi awal bisa ditentukan lewat konstruktor, dan `gagal` yang
// bisa diatur membuat segarkan() dan simpan() melempar exception.
//
// Fake ini meniru API SumberLaporanOffline (pantauSemua, semua, segarkan,
// simpan, ambil) supaya test DaftarViewModel / DetailViewModel nanti bisa
// memakai fake ini tanpa database SQLDelight dan tanpa jaringan.
// Di test Bagian 2 No. 2, FormLaporanViewModel memakai SumberKirimUji
// (karena db = null di test), jadi fake ini disiapkan untuk test-test
// berikutnya — bukan untuk 10 test minggu ini.
class SumberLaporanUji(awal: List<Laporan> = emptyList()) {
    private val _daftar = MutableStateFlow(awal)
    val daftar: Flow<List<Laporan>> = _daftar.asStateFlow()
    var gagal = false

    fun pantauSemua(): Flow<List<Laporan>> = daftar

    suspend fun semua(): List<Laporan> = _daftar.value

    suspend fun segarkan() {
        if (gagal) error("server kampus mati")
        // Versi palsu: tidak mengambil dari jaringan, isi tetap.
    }

    fun simpan(laporan: Laporan) {
        if (gagal) error("database mati")
        val baru = if (laporan.id == 0) {
            laporan.copy(id = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1)
        } else {
            laporan
        }
        _daftar.value = _daftar.value.filter { it.id != baru.id } + baru
    }

    fun ambil(id: Int): Laporan? = _daftar.value.firstOrNull { it.id == id }
}
