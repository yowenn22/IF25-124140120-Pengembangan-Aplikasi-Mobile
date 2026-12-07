package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.data.SumberLaporanJaringan
import com.yowen.laporkampus.data.pesanUntuk
import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Tiga keadaan layar daftar (Bagian 3 No. 2) ditambah keadaan keempat
 * Kosong (Bagian 3 No. 4, tantangan).
 *   Memuat = lagi mengambil data dari server.
 *   Ada    = data berhasil diambil dan tidak kosong.
 *   Error  = gagal, pesannya dari pesanUntuk(), layar menampilkan
 *            tombol "Coba lagi" yang memanggil muat() lagi.
 *   Kosong = berhasil diambil, tapi daftarnya kosong.
 */
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Ada(val semua: List<Laporan>) : DaftarUiState
    data class Error(val pesan: String) : DaftarUiState
    data object Kosong : DaftarUiState
}

class DaftarViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    /** Dipanggil saat layar pertama dibuka dan saat tombol "Coba lagi" ditekan. */
    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                val semua = sumber.semua().sortedBy { it.id }
                if (semua.isEmpty()) DaftarUiState.Kosong
                else DaftarUiState.Ada(semua)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DaftarUiState.Error(pesanUntuk(e))
            }
        }
    }
}
