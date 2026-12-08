package com.yowen.laporkampus.platform

import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Uji versi palsu Minggu 8, Bagian 2 No. 2 dan No. 3.
 * Jalankan: ./gradlew :laporkampus-app:desktopTest
 *
 * Uji ini tidak butuh perangkat atau GPS sungguhan — semua memakai
 * versi palsu, jadi bisa jalan di desktop.
 */
class PlatformPalsuUji {

    @Test
    fun pemberitahuPalsuMenyimpanSemuaPesan() {
        val palsu = PemberitahuPalsu()

        palsu.beriTahu("Laporan terkirim")
        palsu.beriTahu("Draf tersimpan")

        assertEquals(2, palsu.jumlahPesan)
        assertEquals(listOf("Laporan terkirim", "Draf tersimpan"), palsu.semuaPesan)
        assertTrue(palsu.semuaPesan.contains("Laporan terkirim"))

        palsu.bersihkan()
        assertEquals(0, palsu.jumlahPesan)
    }

    @Test
    fun gedungTerdekatDariGerbangUtamaAdalahGedungE() {
        // Posisi: Gerbang Utama ITERA (-5.3582, 105.3118).
        // Jarak yang diharapkan: Gedung E 0,092 km, Gedung F 0,317 km,
        // GKU 1 0,317 km — jadi yang terdekat Gedung E.
        val posisi = Titik(-5.3582, 105.3118)
        assertEquals("Gedung E", gedungTerdekat(posisi)?.nama)
    }

    @Test
    fun gedungKeempatLabtek3MenjadiYangTerdekat() {
        // Tebakan sebelum Run (Bagian 2 No. 1): Labtek 3 paling dekat
        // dengan Gerbang Utama (0,016 km), jadi ia yang terpilih.
        val posisi = Titik(-5.3582, 105.3118)
        val daftar = DAFTAR_GEDUNG + Gedung("Labtek 3", Titik(-5.3583, 105.3119))
        assertEquals("Labtek 3", gedungTerdekat(posisi, daftar)?.nama)
    }

    @Test
    fun penyediaLokasiPalsuMengembalikanHasilDanMencatatPanggilan() = runBlocking {
        val palsu = PenyediaLokasiPalsu(Titik(-5.3800, 105.2990))

        val posisi = palsu.ambil()
        assertEquals(Titik(-5.3800, 105.2990), posisi)
        // Jarak dari titik ini: Gedung F 2,693 km (terdekat),
        // Gedung E 2,738 km, GKU 1 2,855 km.
        assertEquals("Gedung F", gedungTerdekat(posisi!!)?.nama)

        palsu.hasil = null
        assertNull(palsu.ambil())
        assertEquals(2, palsu.dipanggil)
    }
}
