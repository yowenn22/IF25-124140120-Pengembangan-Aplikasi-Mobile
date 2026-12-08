package com.yowen.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val kategori: String = "Fasilitas",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pelapor: String = "Yowen Daniel",
    val tanggal: String = "05 Des 2026",
    /** Minggu 8 Bagian 3: path berkas foto bukti, null kalau belum ada foto. */
    val fotoBukti: String? = null,
    val sedangMenyimpan: Boolean = false,
    val idTersimpan: Int? = null,
    /** Minggu 6: pesan gagal kirim dari pesanUntuk(), ditampilkan di form. */
    val pesanGagal: String? = null
) {
    val galatJudul: String?
        get() = if (judul.isNotBlank()) null else "Judul wajib diisi"

    val galatLokasi: String?
        get() = if (lokasi.isNotBlank()) null else "Alamat / lokasi wajib diisi"

    val galatDeskripsi: String?
        get() = if (deskripsi.isNotBlank()) null else "Deskripsi wajib diisi"

    val bisaSimpan: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() &&
            deskripsi.isNotBlank() && pelapor.isNotBlank() && !sedangMenyimpan
}
