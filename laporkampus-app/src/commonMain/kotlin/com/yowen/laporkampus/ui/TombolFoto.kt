package com.yowen.laporkampus.ui

import androidx.compose.runtime.Composable

/**
 * Tombol "Ambil foto bukti" (Minggu 8 Bagian 3 No. 1).
 *
 * Dideklarasikan di commonMain (expect), diimplementasikan per platform
 * (actual) — polanya sama seperti expect/actual di Hands-on P8
 * (hasCameraPermission). Di Android, tombol ini meminta izin CAMERA
 * lalu membuka kamera dan menyimpan foto ke berkas; di Desktop tidak
 * ada kamera, jadi tombolnya cuma penjelasan (lihat
 * TombolFoto.desktop.kt).
 *
 * @param fotoSaatIni path berkas foto yang sudah diambil, null kalau
 *   belum ada foto.
 * @param onFotoDiambil dipanggil dengan path berkas foto (String)
 *   setelah kamera berhasil menyimpan foto.
 * @param onFotoDihapus dipanggil saat pengguna menekan "Hapus foto".
 */
@Composable
expect fun TombolFoto(
    fotoSaatIni: String?,
    onFotoDiambil: (String) -> Unit,
    onFotoDihapus: () -> Unit
)
