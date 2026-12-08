package com.yowen.laporkampus.ui

import com.yowen.laporkampus.ai.SaranLaporan

// Empat keadaan layar Asisten (Bagian 3 No. 1). Kosong = belum minta saran,
// Memuat = sedang menunggu AI, Saran = saran sudah tampil di kartu,
// Gagal = AI gagal dan layar menampilkan pesan + tombol "Coba lagi".
// Polanya sama seperti AsistenUiState kelompok (Kosong/Memuat/Saran/Gagal).
sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}
