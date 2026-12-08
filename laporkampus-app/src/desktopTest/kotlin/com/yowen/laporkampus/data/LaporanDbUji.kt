package com.yowen.laporkampus.data

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.yowen.laporkampus.db.LaporKampusDb
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Uji Bagian 2 No. 4: simpan dua kali, lalu baca dengan executeAsList.
 * Database di sini IN_MEMORY (khusus untuk uji — datanya hilang saat
 * driver ditutup), jadi Schema.create(driver) harus dipanggil manual
 * dulu, seperti di DriverFactory desktop P7.
 *
 * Jalankan: ./gradlew :laporkampus-app:desktopTest
 *
 * Minggu 8 Bagian 3: simpan() sekarang punya 9 parameter (tambah
 * foto, diisi null karena laporan uji ini tidak punya foto).
 */
class LaporanDbUji {

    @Test
    fun simpanDuaLaluBaca() {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        val db = LaporKampusDb(driver)
        val q = db.laporanQueries

        // Simpan dua kali (id 1 dan 2, dua laporan contoh pertama).
        q.simpan(
            1, "Lampu jalan mati di depan GKU 1", "Fasilitas",
            "Jl. Terusan Ryacudu, depan GKU 1",
            "Lampu jalan sudah mati tiga malam.", "Yowen Daniel",
            "01 Des 2026", null, "Baru"
        )
        q.simpan(
            2, "AC rusak di Labtek 3", "Fasilitas",
            "Labtek 3, Ruang 301",
            "AC hanya mengeluarkan angin panas.", "Sinta",
            "01 Des 2026", null, "Diproses"
        )

        val semua = q.semua().executeAsList()
        println("Jumlah: ${semua.size}")
        semua.forEach { println("#${it.id} ${it.judul} — ${it.lokasi} (${it.status})") }

        assertEquals(2, semua.size)
        assertEquals("Lampu jalan mati di depan GKU 1", semua[0].judul)
        assertEquals("AC rusak di Labtek 3", semua[1].judul)
    }
}
