package com.yowen.laporkampus.ui

import com.yowen.laporkampus.ai.AsistenGagal
import com.yowen.laporkampus.ai.AsistenPalsu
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
import kotlin.test.assertIs

// Tiga test AsistenViewModel (Bagian 2 No. 3): awal Kosong, berhasil
// Saran, gagal Gagal. Semua tanpa internet dan tanpa kunci API —
// AsistenPalsu menjawab dari kata kunci, AsistenGagal selalu gagal.
// Polanya sama seperti AsistenViewModelTest di proyek kelompok.
@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    @BeforeTest
    fun mulai() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun awalnyaKosong() {
        val vm = AsistenViewModel(AsistenPalsu(jeda = 0))
        assertEquals(AsistenUiState.Kosong, vm.uiState.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        val vm = AsistenViewModel(AsistenPalsu(jeda = 0))
        vm.ubahJudul("Atap bocor")
        vm.ubahLokasi("Gedung E")
        vm.ubahDeskripsi("Atap bocor di Gedung E, air masuk ke kelas.")
        vm.minta()
        advanceUntilIdle()
        val ui = assertIs<AsistenUiState.Saran>(vm.uiState.value)
        assertEquals("Fasilitas", ui.saran.kategori)
        assertEquals("Tinggi", ui.saran.urgensi)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        val vm = AsistenViewModel(AsistenGagal("kuota habis"))
        vm.ubahDeskripsi("Atap bocor di Gedung E.")
        vm.minta()
        advanceUntilIdle()
        val ui = assertIs<AsistenUiState.Gagal>(vm.uiState.value)
        assertEquals("kuota habis", ui.pesan)
    }
}
