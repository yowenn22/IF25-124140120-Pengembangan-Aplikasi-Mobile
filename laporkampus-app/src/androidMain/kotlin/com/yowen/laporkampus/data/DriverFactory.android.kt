package com.yowen.laporkampus.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.yowen.laporkampus.db.LaporKampusDb

// Android: driver SQLite bawaan Android. Berkasnya "laporkampus.db"
// di direktori database aplikasi. Skema dibuat otomatis dari
// parameter LaporKampusDb.Schema — tidak perlu Schema.create() manual.
actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(LaporKampusDb.Schema, context, "laporkampus.db")
}
