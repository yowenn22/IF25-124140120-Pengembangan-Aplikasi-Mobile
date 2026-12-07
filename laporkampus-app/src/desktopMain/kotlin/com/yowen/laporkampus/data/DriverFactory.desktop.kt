package com.yowen.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.yowen.laporkampus.db.LaporKampusDb
import java.io.File
import java.util.Properties

// Desktop (JVM): driver JDBC SQLite ke BERKAS, bukan in-memory.
// Beda dengan P7: driver desktop di P7 pakai JdbcSqliteDriver.IN_MEMORY,
// jadi datanya reset tiap proses desktop di-restart. Di sini dipakai
// berkas di ~/.laporkampus/laporkampus.db, supaya data bertahan
// lintas restart — itu yang diuji di Bagian 3 No. 2 dan tantangan
// Bagian 4 No. 2 (driver desktop menjadi berkas).
// Skema dibuat otomatis karena LaporKampusDb.Schema dikirim ke
// constructor JdbcSqliteDriver — tidak perlu Schema.create() manual.
actual class DriverFactory(
    private val berkas: File = File(
        System.getProperty("user.home"),
        ".laporkampus/laporkampus.db"
    )
) {
    actual fun createDriver(): SqlDriver {
        berkas.parentFile?.mkdirs()
        return JdbcSqliteDriver(
            "jdbc:sqlite:${berkas.absolutePath}",
            Properties(),
            LaporKampusDb.Schema
        )
    }
}
