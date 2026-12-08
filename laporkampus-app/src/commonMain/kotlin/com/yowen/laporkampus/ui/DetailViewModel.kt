package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.Laporan
import com.yowen.laporkampus.model.StatusLaporan
import com.yowen.laporkampus.model.berikutnya
import com.yowen.laporkampus.model.label
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull

/**
 * Tiga keadaan layar detail (Bagian 3 Minggu 5).
 * Memuat = nilai awal stateIn, sebelum Flow pertama kali mengeluarkan data.
 * Ada = laporan dengan id itu ketemu.
 * TidakDitemukan = tidak ada laporan dengan id itu (misalnya id 999).
 *
 * Minggu 7: Detail tidak lagi membaca PenyimpananLaporan (memori),
 * tapi membaca database langsung lewat laporanQueries.byId(id)
 * sebagai Flow — jadi detail laporan yang tersimpan tetap bisa
 * dibuka walau aplikasi baru dibuka ulang tanpa internet. Ubah
 * status juga menulis ke database (query ubahStatus di Laporan.sq),
 * bukan ke memori.
 *
 * Minggu 8 Bagian 3: path foto bukti (baris.foto) ikut dipetakan ke
 * model Laporan, supaya LayarDetail bisa menampilkan nama berkas
 * foto bukti laporan itu.
 */
sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(
    private val id: Int,
    db: LaporKampusDb
) : ViewModel() {
    private val q = db.laporanQueries

    val uiState: StateFlow<DetailUiState> =
        q.byId(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.Default)
            .map { baris ->
                if (baris == null) DetailUiState.TidakDitemukan
                else DetailUiState.Ada(
                    Laporan(
                        id = baris.id.toInt(),
                        judul = baris.judul,
                        kategori = baris.kategori,
                        lokasi = baris.lokasi,
                        deskripsi = baris.deskripsi,
                        pelapor = baris.pelapor,
                        tanggal = baris.tanggal,
                        foto = baris.foto,
                        status = when (baris.status) {
                            "Diproses" -> StatusLaporan.Diproses
                            "Selesai" -> StatusLaporan.Selesai
                            else -> StatusLaporan.Baru
                        }
                    )
                )
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Memuat)

    fun ubahStatus(statusBaru: StatusLaporan) {
        q.ubahStatus(statusBaru.label(), id.toLong())
    }

    /** Baru -> Diproses -> Selesai. Dipakai tombol di LayarDetail. */
    fun majuStatus() {
        val laporan = (uiState.value as? DetailUiState.Ada)?.laporan ?: return
        laporan.status.berikutnya()?.let { ubahStatus(it) }
    }
}
