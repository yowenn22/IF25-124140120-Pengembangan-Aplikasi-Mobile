package com.yowen.laporkampus.data

import com.yowen.laporkampus.db.DrafQueries
import com.yowen.laporkampus.db.DrafLaporan
import com.yowen.laporkampus.ui.FormLaporanUiState

// Polanya sama seperti SumberDraf di proyek kelompok: draf cuma satu
// baris (id = 1) di tabel DrafLaporan. Simpan baru menimpa draf lama
// (INSERT OR REPLACE di Draf.sq).
class SumberDraf(private val q: DrafQueries) {

    /** Draf terakhir, null kalau belum pernah ada isian. */
    fun ambil(): DrafLaporan? = q.ambilDraf().executeAsOneOrNull()

    /**
     * Simpan isi form sebagai draf. Kalau form masih kosong (judul,
     * lokasi, dan deskripsi semua kosong), draf lama justru dihapus —
     * supaya form kosong tidak menghidupkan draf lama saat dibuka lagi.
     * Kategori dan pelapor tidak dihitung, karena keduanya sudah ada
     * nilai defaultnya ("Fasilitas" dan "Yowen Daniel").
     *
     * Minggu 8 Bagian 3: path foto bukti (s.fotoBukti) ikut tersimpan
     * di draf, supaya foto yang sudah diambil tidak hilang kalau form
     * ditutup sebelum laporan dikirim.
     */
    fun simpan(s: FormLaporanUiState) {
        if (s.judul.isBlank() && s.lokasi.isBlank() && s.deskripsi.isBlank()) {
            q.hapusDraf()
        } else {
            q.simpanDraf(s.judul, s.kategori, s.lokasi, s.deskripsi, s.pelapor, s.tanggal, s.fotoBukti)
        }
    }

    /** Hapus draf (dipanggil setelah laporan berhasil dikirim). */
    fun hapus() {
        q.hapusDraf()
    }
}
