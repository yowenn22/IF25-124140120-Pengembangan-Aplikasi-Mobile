package com.yowen.laporkampus.ai

import com.yowen.laporkampus.model.Laporan

// Kontrak asisten AI LaporKampus. Layar dan ViewModel hanya kenal interface
// ini, jadi implementasinya bisa diganti tanpa mengubah layar:
// AsistenPalsu (tanpa internet, untuk latihan dan test), AsistenGemini
// (memanggil API sungguhan), AsistenGagal (selalu gagal, untuk uji tampilan
// Gagal dan untuk unit test Pertemuan 10).
interface Asisten {
    val nama: String
    suspend fun sarankan(laporan: Laporan): Result<SaranLaporan>
}
