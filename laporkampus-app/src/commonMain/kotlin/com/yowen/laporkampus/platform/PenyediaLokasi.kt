package com.yowen.laporkampus.platform

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sqrt

/**
 * PenyediaLokasi — interface fitur platform kelompok (Minggu 8, Bagian 2 No. 3).
 *
 * Polanya sama seperti di proyek kelompok (TebenganKampus, commit
 * checkpoint Minggu 8 3a882e4): interface ditulis di commonMain,
 * implementasi aslinya per platform (Android pakai LocationManager,
 * desktop mengembalikan null), dan versi palsunya untuk unit test.
 * Di LaporKampus, lokasi dipakai untuk mengisi lokasi laporan dari
 * posisi pelapor (gedung terdekat di kampus ITERA).
 */
interface PenyediaLokasi {
    suspend fun ambil(): Titik?
}

/** Satu titik di peta: garis lintang dan garis bujur. */
data class Titik(val lat: Double, val lon: Double)

/** Satu gedung di kampus ITERA. */
data class Gedung(val nama: String, val titik: Titik)

/** Daftar gedung contoh di sekitar ITERA (dipakai di Bagian 2 No. 1). */
val DAFTAR_GEDUNG = listOf(
    Gedung("Gedung E", Titik(-5.3590, 105.3120)),
    Gedung("Gedung F", Titik(-5.3605, 105.3135)),
    Gedung("GKU 1", Titik(-5.3565, 105.3095)),
)

/**
 * Jarak lurus dua titik dalam kilometer. Rumusnya sama seperti
 * jarakKm di proyek kelompok: 1 derajat lintang kira-kira 111 km,
 * dan jarak bujur dikali cosinus lintang.
 */
fun jarakKm(a: Titik, b: Titik): Double {
    val dLat = (a.lat - b.lat) * 111.0
    val dLon = (a.lon - b.lon) * 111.0 * cos(a.lat * PI / 180)
    return sqrt(dLat * dLat + dLon * dLon)
}

/**
 * Gedung terdekat dari posisi (Minggu 8, Bagian 2 No. 1).
 * Fungsi biasa di commonMain — murni hitungan, sama di semua platform,
 * jadi tidak perlu expect/actual. Mengembalikan null kalau daftar kosong.
 */
fun gedungTerdekat(posisi: Titik, daftar: List<Gedung> = DAFTAR_GEDUNG): Gedung? =
    daftar.minByOrNull { jarakKm(posisi, it.titik) }
