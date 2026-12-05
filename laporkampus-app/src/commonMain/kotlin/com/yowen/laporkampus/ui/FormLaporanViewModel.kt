package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(80)) }
    fun ubahKategori(kategori: String) = _uiState.update { it.copy(kategori = kategori) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks.take(80)) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks.take(300)) }
    fun ubahPelapor(teks: String) = _uiState.update { it.copy(pelapor = teks.take(40)) }

    fun simpan() {
        val s = _uiState.value
        if (!s.bisaSimpan) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true) }
            delay(800)
            val id = PenyimpananLaporan.tambah(
                judul = s.judul.trim(),
                kategori = s.kategori,
                lokasi = s.lokasi.trim(),
                deskripsi = s.deskripsi.trim(),
                pelapor = s.pelapor.trim(),
                tanggal = s.tanggal
            )
            // idTersimpan diisi SEKALI di sini. FormLaporanScreen mengamatinya
            // lewat LaunchedEffect dan memanggil selesai(id) — lihat file itu.
            _uiState.value = FormLaporanUiState(idTersimpan = id)
        }
    }
}
