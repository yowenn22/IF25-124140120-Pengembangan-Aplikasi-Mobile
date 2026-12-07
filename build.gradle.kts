plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinSerialization) apply false
    // Minggu 7: plugin SQLDelight, didaftarkan di root supaya bisa
    // dipakai modul laporkampus-app. Tanpa baris ini, sync gagal
    // dengan plugin-not-found (sama seperti kotlinSerialization
    // di Minggu 5).
    alias(libs.plugins.sqlDelight) apply false
}
