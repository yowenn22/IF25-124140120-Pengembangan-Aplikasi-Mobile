package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan
import java.io.IOException

// Fake pengganti SumberLaporanJaringan untuk test (Bagian 2 No. 1).
// Polanya sama seperti SumberTebenganUji di proyek kelompok: isi yang
// terkirim tercatat di `terkirim`, dan `gagal` yang bisa diatur membuat
// kirim() melempar exception — jadi test "gagal" tidak butuh mematikan
// internet atau server sungguhan.
//
// Dipakai di FormLaporanViewModelTest dengan FormLaporanViewModel yang
// konstruktornya menerima SumberKirim (lihat patch/SumberKirim.kt).
class SumberKirimUji : SumberKirim {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    override suspend fun kirim(baru: Laporan): String {
        if (gagal) throw IOException("Tidak ada koneksi internet")
        terkirim += baru
        return "Laporan terkirim"
    }
}
