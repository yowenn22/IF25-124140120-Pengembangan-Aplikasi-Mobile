package com.yowen.laporkampus.data

import app.cash.sqldelight.db.SqlDriver

// expect/actual, pola yang sama seperti P7 (DatabaseDriverFactory) dan
// kelompok (DriverFactory). Deklarasi di sini (commonMain), implementasi
// di tiap platform:
// - androidMain -> AndroidSqliteDriver (butuh Context)
// - desktopMain -> JdbcSqliteDriver (berkas, bukan in-memory)
expect class DriverFactory {
    fun createDriver(): SqlDriver
}
