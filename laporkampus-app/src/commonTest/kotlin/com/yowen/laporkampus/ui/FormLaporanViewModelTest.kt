package com.yowen.laporkampus.ui

import com.yowen.laporkampus.data.SumberKirimUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull

// Dua test FormLaporanViewModel (Bagian 2 No. 2): berhasil dan gagal.
// db = null di test, jadi tidak ada draf otomatis dan tidak ada database —
// simpan() memakai PenyimpananLaporan (memori) seperti di Minggu 6.
// Main dispatcher diganti UnconfinedTestDispatcher supaya coroutine
// viewModelScope langsung jalan tanpa menunggu scheduler test
// (lihat penjelasan di LANGKAH-MANUAL-M10-BAGIAN1-2.md).
@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {

    @BeforeTest
    fun mulai() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    private fun FormLaporanViewModel.isiLengkap() {
        ubahJudul("Atap bocor di Gedung E")
        ubahLokasi("Gedung E")
        ubahDeskripsi("Air masuk ke kelas saat hujan.")
    }

    @Test
    fun simpanBerhasilMengosongkanFormDanMenyimpanId() = runTest {
        // Arrange: sumber normal, form diisi lengkap.
        val sumber = SumberKirimUji()
        val vm = FormLaporanViewModel(db = null, sumber = sumber)
        vm.isiLengkap()
        // Act: simpan.
        vm.simpan()
        advanceUntilIdle()
        // Assert: laporan terkirim, form kosong, id tersimpan ada.
        assertEquals(1, sumber.terkirim.size)
        assertEquals("Atap bocor di Gedung E", sumber.terkirim.first().judul)
        assertNotNull(vm.uiState.value.idTersimpan)
        assertEquals("", vm.uiState.value.judul)
        assertNull(vm.uiState.value.pesanGagal)
    }

    @Test
    fun simpanGagalTidakMenghapusIsian() = runTest {
        // Arrange: sumber diatur gagal, form diisi lengkap.
        val sumber = SumberKirimUji().also { it.gagal = true }
        val vm = FormLaporanViewModel(db = null, sumber = sumber)
        vm.isiLengkap()
        // Act: simpan.
        vm.simpan()
        advanceUntilIdle()
        // Assert: isian tetap, pesan gagal tampil, tidak ada yang terkirim.
        assertEquals("Atap bocor di Gedung E", vm.uiState.value.judul)
        assertEquals(
            "Tidak ada koneksi internet. Periksa internet, lalu coba lagi.",
            vm.uiState.value.pesanGagal
        )
        assertFalse(vm.uiState.value.sedangMenyimpan)
        assertNull(vm.uiState.value.idTersimpan)
        assertEquals(0, sumber.terkirim.size)
    }
}
