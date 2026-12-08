package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan

// Kontrak pengiriman laporan (baru di Minggu 10).
// FormLaporanViewModel hanya kenal interface ini, bukan class jaringan
// langsung — jadi di test, sumber aslinya bisa diganti fake
// (SumberKirimUji) tanpa mengubah ViewModel. Polanya sama seperti
// interface Asisten di Minggu 9 dan Sumber<Tebengan> di proyek kelompok.
interface SumberKirim {
    suspend fun kirim(baru: Laporan): String
}
