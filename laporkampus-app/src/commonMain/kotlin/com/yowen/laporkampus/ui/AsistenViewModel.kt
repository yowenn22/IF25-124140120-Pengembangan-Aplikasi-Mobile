package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.ai.Asisten
import com.yowen.laporkampus.ai.SaranLaporan
import com.yowen.laporkampus.ai.pesanAsisten
import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ViewModel layar Asisten. Menerima Asisten apa saja (palsu, Gemini, gagal)
// lewat konstruktor — layar tidak tahu dan tidak peduli yang dipakai yang
// mana, jadi ganti implementasi cukup satu baris di titik pembuatan
// (Bagian 3 No. 2).
class AsistenViewModel(private val asisten: Asisten) : ViewModel() {
    private val _uiState = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val uiState = _uiState.asStateFlow()

    private val _judul = MutableStateFlow("")
    val judul = _judul.asStateFlow()

    private val _lokasi = MutableStateFlow("")
    val lokasi = _lokasi.asStateFlow()

    private val _deskripsi = MutableStateFlow("")
    val deskripsi = _deskripsi.asStateFlow()

    val namaAsisten: String get() = asisten.nama

    fun ubahJudul(teks: String) { _judul.value = teks }
    fun ubahLokasi(teks: String) { _lokasi.value = teks }
    fun ubahDeskripsi(teks: String) { _deskripsi.value = teks.take(1000) }

    fun minta() {
        val draf = Laporan(
            id = 0,
            judul = _judul.value,
            kategori = "Lainnya",
            lokasi = _lokasi.value,
            deskripsi = _deskripsi.value,
            pelapor = "",
            tanggal = ""
        )
        if (draf.deskripsi.isBlank() || _uiState.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _uiState.value = AsistenUiState.Memuat
            _uiState.value = asisten.sarankan(draf).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal(pesanAsisten(it)) }
            )
        }
    }

    fun abaikan() {
        _uiState.value = AsistenUiState.Kosong
    }

    // Pakai saran: kirim saran ke form lewat callback, lalu kosongkan layar.
    // Keputusan akhir tetap di form — pengguna memeriksa dan boleh mengubah
    // kategori dan urgensi sebelum laporan dikirim.
    fun pakai(isiForm: (SaranLaporan) -> Unit) {
        val s = _uiState.value as? AsistenUiState.Saran ?: return
        isiForm(s.saran)
        _uiState.value = AsistenUiState.Kosong
    }
}
