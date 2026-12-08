package com.yowen.laporkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.yowen.laporkampus.data.SumberKirimUji
import kotlin.test.Test

// Satu UI test form (Bagian 2 No. 4) dengan runComposeUiTest.
// Polanya sama seperti FormTebenganUiTest di proyek kelompok.
// Perhatian: FormLaporanScreen di sini memakai db = null dan ViewModel
// dengan fake — jadi test ini tidak butuh database dan tidak butuh
// internet. Butuh patch: parameter db di FormLaporanScreen diubah jadi
// `db: LaporKampusDb? = null` (lihat patch/PATCH-build-dan-produksi.md).
@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {

    @Test
    fun tombolSimpanAktifSetelahFormDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(
                selesai = {},
                kembali = {},
                db = null,
                vm = FormLaporanViewModel(db = null, sumber = SumberKirimUji())
            )
        }
        // Arrange + Act + Assert: form kosong -> tombol tidak aktif.
        onNodeWithText("Simpan laporan").performScrollTo().assertIsNotEnabled()
        // Act: isi tiga kolom wajib.
        onNodeWithText("Judul laporan").performScrollTo()
            .performTextInput("Atap bocor di Gedung E")
        onNodeWithText("Alamat / lokasi").performScrollTo()
            .performTextInput("Gedung E")
        onNodeWithText("Deskripsi").performScrollTo()
            .performTextInput("Air masuk ke kelas saat hujan.")
        // Assert: tombol menjadi aktif.
        onNodeWithText("Simpan laporan").performScrollTo().assertIsEnabled()
    }
}
