package com.yowen.laporkampus.ui

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

// Empat test bisaKirim (Bagian 1 No. 2), pola Arrange-Act-Assert.
// Jalankan: ./gradlew :laporkampus-app:desktopTest
// (commonTest ikut jalan di task desktopTest.)
//
// Test yang paling berharga adalah yang menjaga bug lama agar tidak
// kembali — test (c) di bawah menjaga bug "judul berisi spasi lolos
// validasi" (lihat Bagian 1 No. 3).

private val LENGKAP = FormLaporanUiState(
    judul = "Atap bocor di Gedung E",
    lokasi = "Gedung E",
    deskripsi = "Air masuk ke kelas saat hujan."
)

class FormLaporanUiStateTest {

    @Test
    fun formKosongTidakBisaDisimpan() {
        // Arrange: form baru, semua isian kosong.
        val state = FormLaporanUiState()
        // Act: baca bisaSimpan.
        val hasil = state.bisaSimpan
        // Assert: tidak bisa disimpan.
        assertFalse(hasil)
    }

    @Test
    fun formLengkapBisaDisimpan() {
        // Arrange: semua isian terisi.
        val state = LENGKAP
        // Act + Assert: bisa disimpan.
        assertTrue(state.bisaSimpan)
    }

    @Test
    fun judulHanyaSpasiTidakBisaDisimpan() {
        // Arrange: judul berisi spasi saja.
        val state = LENGKAP.copy(judul = "   ")
        // Act: baca galatJudul dan bisaSimpan.
        // Assert: ada galat judul dan form tidak bisa disimpan.
        // (Spasi bukan isian — isNotBlank menganggap "   " kosong.)
        assertEquals("Judul wajib diisi", state.galatJudul)
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun deskripsiKosongMunculGalatDanTidakBisaDisimpan() {
        // Arrange: deskripsi dikosongkan.
        val state = LENGKAP.copy(deskripsi = "")
        // Act: baca galatDeskripsi dan bisaSimpan.
        // Assert: ada galat deskripsi dan form tidak bisa disimpan.
        assertEquals("Deskripsi wajib diisi", state.galatDeskripsi)
        assertFalse(state.bisaSimpan)
        assertNull(LENGKAP.galatDeskripsi)
    }
}
