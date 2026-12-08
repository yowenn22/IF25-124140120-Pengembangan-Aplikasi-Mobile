package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan
import com.yowen.laporkampus.model.StatusLaporan
import com.yowen.laporkampus.model.berikutnya
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Satu-satunya sumber data laporan selama aplikasi berjalan.
 * Mirip PenyimpananTebengan di proyek kelompok.
 *
 * Catatan untuk Pertemuan 6: data di sini masih di memori (MutableStateFlow),
 * jadi laporan baru hilang saat aplikasi ditutup. Itulah masalah yang
 * diselesaikan di Bagian 4 dengan penyimpanan lokal.
 */
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(
        judul: String,
        kategori: String,
        lokasi: String,
        deskripsi: String,
        pelapor: String,
        tanggal: String = "05 Des 2026",
        // Minggu 8 Bagian 3: path berkas foto bukti (null kalau tidak ada foto).
        foto: String? = null
    ): Int {
        var idBaru = 0
        _daftar.update { lama ->
            idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Laporan(idBaru, judul, kategori, lokasi, deskripsi, pelapor, tanggal, foto)
        }
        return idBaru
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { if (it.id == id) it.copy(status = statusBaru) else it }
        }
    }

    /** Baru -> Diproses -> Selesai. Tidak berubah kalau sudah Selesai. */
    fun majuStatus(id: Int) {
        _daftar.update { lama ->
            lama.map {
                if (it.id != id) it
                else {
                    val lanjut = it.status.berikutnya() ?: return@map it
                    it.copy(status = lanjut)
                }
            }
        }
    }
}
