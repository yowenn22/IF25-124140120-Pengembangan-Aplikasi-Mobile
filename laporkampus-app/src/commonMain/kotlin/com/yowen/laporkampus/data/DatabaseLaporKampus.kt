package com.yowen.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.label

/** Membuat database dari driver platform (lihat DriverFactory). */
fun buatDatabase(driver: SqlDriver): LaporKampusDb = LaporKampusDb(driver)

/**
 * Isi database dengan 10 laporan contoh (id 1–10, id 7 = "Atap bocor
 * di Gedung E") kalau database masih kosong. Dipanggil sekali di
 * MainActivity / Main desktop, sebelum App() dibuka.
 *
 * Kenapa perlu seed: sebelum segarkan() pertama berhasil, daftar
 * harus tetap ada isinya supaya demo mode pesawat (Bagian 3 No. 2)
 * bisa menunjukkan "daftar terakhir tetap tampil" walau server
 * belum pernah dihubungi. Setelah segarkan() berhasil, isi seed ini
 * diganti 100 laporan dari server — itu memang perilaku offline-first:
 * database selalu menampung data terakhir yang berhasil diambil.
 */
fun LaporKampusDb.seedJikaKosong() {
    val q = laporanQueries
    if (q.semua().executeAsList().isEmpty()) {
        transaction {
            contohLaporan.forEach { l ->
                q.simpan(
                    l.id.toLong(), l.judul, l.kategori, l.lokasi,
                    l.deskripsi, l.pelapor, l.tanggal, l.status.label()
                )
            }
        }
    }
}
