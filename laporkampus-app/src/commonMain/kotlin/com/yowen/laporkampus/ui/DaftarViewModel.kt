package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.data.SumberLaporanOffline
import com.yowen.laporkampus.data.pesanUntuk
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Keadaan layar daftar, Minggu 7 (offline-first).
 * Pola combine() ini sama seperti DaftarViewModel di proyek kelompok:
 *   Memuat = database masih kosong dan segarkan() sedang berjalan.
 *   Ada    = database punya data. Kalau segarkan() terakhir gagal,
 *            luring = true dan layar menampilkan pita "Offline".
 *   Error  = database kosong DAN segarkan() gagal (misalnya mode
 *            pesawat di buka pertama) — tombol "Coba lagi" memanggil
 *            muat() lagi.
 *   Kosong = segarkan() berhasil, tapi server mengembalikan daftar kosong.
 */
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Ada(val semua: List<Laporan>, val luring: Boolean = false) : DaftarUiState
    data class Error(val pesan: String) : DaftarUiState
    data object Kosong : DaftarUiState
}

class DaftarViewModel(db: LaporKampusDb) : ViewModel() {
    private val offline = SumberLaporanOffline(db)
    private val galat = MutableStateFlow<String?>(null)
    private val menyegarkan = MutableStateFlow(false)

    val uiState: StateFlow<DaftarUiState> =
        combine(offline.pantauSemua(), galat, menyegarkan) { semua, pesan, segar ->
            when {
                semua.isNotEmpty() ->
                    DaftarUiState.Ada(semua.sortedBy { it.id }, luring = pesan != null)
                segar -> DaftarUiState.Memuat
                pesan != null -> DaftarUiState.Error(pesan)
                else -> DaftarUiState.Kosong
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DaftarUiState.Memuat)

    init {
        muat()
    }

    /** Dipanggil saat layar pertama dibuka dan saat tombol "Coba lagi" ditekan. */
    fun muat() {
        viewModelScope.launch {
            menyegarkan.value = true
            galat.value = try {
                offline.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                pesanUntuk(e)
            }
            menyegarkan.value = false
        }
    }
}
