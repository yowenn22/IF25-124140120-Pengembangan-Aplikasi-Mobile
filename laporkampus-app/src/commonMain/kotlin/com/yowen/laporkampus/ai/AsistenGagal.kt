package com.yowen.laporkampus.ai

import com.yowen.laporkampus.model.Laporan

// Selalu mengembalikan Result.failure. Dipakai untuk memastikan layar
// menampilkan keadaan Gagal tanpa crash (Bagian 3 No. 3), dan akan dipakai
// lagi di unit test Pertemuan 10 — jadi layar yang tahan gagal bisa diuji
// tanpa mematikan internet atau merusak kunci API.
class AsistenGagal(
    private val pesan: String = "Asisten sedang tidak bisa dihubungi."
) : Asisten {
    override val nama = "Asisten gagal"

    override suspend fun sarankan(laporan: Laporan): Result<SaranLaporan> =
        Result.failure(IllegalStateException(pesan))
}
