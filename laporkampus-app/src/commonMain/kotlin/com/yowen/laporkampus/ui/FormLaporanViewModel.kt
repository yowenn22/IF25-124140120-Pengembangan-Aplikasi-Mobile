package com.yowen.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yowen.laporkampus.data.SumberKirim
import com.yowen.laporkampus.data.SumberLaporanJaringan
import com.yowen.laporkampus.data.SumberLaporanOffline
import com.yowen.laporkampus.data.pesanUntuk
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Form laporan, Minggu 7: tambah draf otomatis + simpan ke database.
 *
 * Draf otomatis (Bagian 3 No. 3), polanya sama seperti
 * FormTebenganViewModel di proyek kelompok: saat form dibuka, draf
 * terakhir dimuat kembali; setiap isian berubah, state form disimpan
 * sebagai draf setelah jeda 500 ms (debounce) supaya tidak menulis
 * database di tiap ketikan. Setelah laporan berhasil dikirim, draf
 * dihapus supaya form berikutnya mulai kosong.
 *
 * Kalau db = null (misalnya di preview), form berperilaku seperti
 * Minggu 6: tidak ada draf dan laporan baru disimpan ke
 * PenyimpananLaporan (memori).
 *
 * Minggu 8 Bagian 3: tambah ubahFoto(path) — dipanggil TombolFoto
 * setelah kamera berhasil menyimpan foto. Path foto ikut tersimpan
 * di draf otomatis (lewat SumberDraf, karena fotoBukti bagian dari
 * FormLaporanUiState) dan ikut terkirim sebagai bagian dari Laporan
 * saat simpan() berhasil.
 */
@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    db: LaporKampusDb? = null,
    private val sumber: SumberKirim = SumberLaporanJaringan()
) : ViewModel() {
    private val draf = db?.let { com.yowen.laporkampus.data.SumberDraf(it.drafQueries) }
    private val offline = db?.let { SumberLaporanOffline(it) }

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // Muat draf terakhir (kalau ada) begitu form dibuka.
        draf?.ambil()?.let { x ->
            _uiState.value = FormLaporanUiState(
                judul = x.judul,
                kategori = x.kategori,
                lokasi = x.lokasi,
                deskripsi = x.deskripsi,
                pelapor = x.pelapor,
                tanggal = x.tanggal,
                fotoBukti = x.foto
            )
        }
        // Simpan draf otomatis, 500 ms setelah isian terakhir berubah.
        if (draf != null) {
            viewModelScope.launch {
                _uiState
                    .map { it.copy(sedangMenyimpan = false, idTersimpan = null, pesanGagal = null) }
                    .distinctUntilChanged()
                    .debounce(500)
                    .collect { draf.simpan(it) }
            }
        }
    }

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks.take(80)) }
    fun ubahKategori(kategori: String) = _uiState.update { it.copy(kategori = kategori) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks.take(80)) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks.take(300)) }
    fun ubahPelapor(teks: String) = _uiState.update { it.copy(pelapor = teks.take(40)) }

    /** Minggu 8 Bagian 3: simpan path berkas foto bukti ke state form. */
    fun ubahFoto(path: String?) = _uiState.update { it.copy(fotoBukti = path) }

    /**
     * Minggu 6: simpan memanggil sumber.kirim() (POST ke JSONPlaceholder).
     * Form hanya kembali kalau pesannya persis "Laporan terkirim".
     *
     * Minggu 7: setelah kirim berhasil, laporan baru juga disimpan ke
     * database (offline.simpan) supaya Detail-nya bisa dibuka dari
     * database, dan draf dihapus. Kalau gagal, form tetap di tempat,
     * draf tetap ada, dan pesanGagal ditampilkan.
     *
     * Minggu 8: path foto bukti (s.fotoBukti) ikut dibawa ke Laporan
     * baru, jadi Detail bisa menampilkan nama berkas fotonya.
     */
    fun simpan() {
        val s = _uiState.value
        if (!s.bisaSimpan) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMenyimpan = true, pesanGagal = null) }
            try {
                val laporanBaru = Laporan(
                    id = 0,
                    judul = s.judul.trim(),
                    kategori = s.kategori,
                    lokasi = s.lokasi.trim(),
                    deskripsi = s.deskripsi.trim(),
                    pelapor = s.pelapor.trim(),
                    tanggal = s.tanggal,
                    foto = s.fotoBukti
                )
                val pesan = sumber.kirim(laporanBaru)
                if (pesan == "Laporan terkirim") {
                    val idBaru = if (offline != null) {
                        (offline.semua().maxOfOrNull { it.id } ?: 0) + 1
                    } else {
                        com.yowen.laporkampus.data.PenyimpananLaporan.tambah(
                            judul = s.judul.trim(),
                            kategori = s.kategori,
                            lokasi = s.lokasi.trim(),
                            deskripsi = s.deskripsi.trim(),
                            pelapor = s.pelapor.trim(),
                            tanggal = s.tanggal,
                            foto = s.fotoBukti
                        )
                    }
                    if (offline != null) {
                        offline.simpan(laporanBaru.copy(id = idBaru))
                    }
                    draf?.hapus()
                    // idTersimpan diisi SEKALI di sini. FormLaporanScreen
                    // mengamatinya lewat LaunchedEffect dan memanggil
                    // selesai(id) — lihat file itu.
                    _uiState.value = FormLaporanUiState(idTersimpan = idBaru)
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
