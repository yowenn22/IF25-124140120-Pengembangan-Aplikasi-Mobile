package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.data.PenyimpananLaporan
import com.yowen.laporkampus.data.SumberLaporanJaringan
import com.yowen.laporkampus.data.pesanUntuk
import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(80)) }
    fun ubahKategori(kategori: String) = _uiState.update { it.copy(kategori = kategori) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks.take(80)) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks.take(300)) }
    fun ubahPelapor(teks: String) = _uiState.update { it.copy(pelapor = teks.take(40)) }

    /**
     * Minggu 6: simpan tidak lagi langsung ke PenyimpananLaporan,
     * tapi memanggil sumber.kirim() (POST ke JSONPlaceholder).
     * Form hanya kembali kalau pesannya persis "Laporan terkirim"
     * (dibandingkan string persis, bukan sekadar sukses HTTP).
     * Kalau gagal, form tetap di tempat dan menampilkan pesanGagal.
     *
     * Catatan: JSONPlaceholder tidak benar-benar menyimpan data,
     * jadi setelah kirim berhasil, salinan lokal tetap ditambahkan
     * supaya Detail laporan baru bisa dibuka dari Daftar.
     */
    fun simpan() {
        val s = _uiState.value
        if (!s.bisaSimpan) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true, pesanGagal = null) }
            try {
                val pesan = sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = s.judul.trim(),
                        kategori = s.kategori,
                        lokasi = s.lokasi.trim(),
                        deskripsi = s.deskripsi.trim(),
                        pelapor = s.pelapor.trim(),
                        tanggal = s.tanggal
                    )
                )
                if (pesan == "Laporan terkirim") {
                    val id = PenyimpananLaporan.tambah(
                        judul = s.judul.trim(),
                        kategori = s.kategori,
                        lokasi = s.lokasi.trim(),
                        deskripsi = s.deskripsi.trim(),
                        pelapor = s.pelapor.trim(),
                        tanggal = s.tanggal
                    )
                    // idTersimpan diisi SEKALI di sini. FormLaporanScreen
                    // mengamatinya lewat LaunchedEffect dan memanggil
                    // selesai(id) — lihat file itu.
                    _uiState.value = FormLaporanUiState(idTersimpan = id)
                } else {
                    _uiState.update { it.copy(sedangMenyimpan = false, pesanGagal = pesan) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(sedangMenyimpan = false, pesanGagal = pesanUntuk(e)) }
            }
        }
    }
}
