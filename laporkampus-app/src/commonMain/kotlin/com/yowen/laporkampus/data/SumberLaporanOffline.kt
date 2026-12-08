package com.yowen.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.yowen.laporkampus.db.Laporan as LaporanBaris
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.Laporan
import com.yowen.laporkampus.model.StatusLaporan
import com.yowen.laporkampus.model.label
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

// Nama kelas baris hasil generate (db.Laporan) sama dengan model
// aplikasi (model.Laporan), jadi di sini dipakai alias LaporanBaris.
// Isinya sama, cuma tipenya beda: id di database Long, di model Int,
// status di database String ("Baru"/"Diproses"/"Selesai").

/** Baris database -> model aplikasi. */
fun LaporanBaris.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    kategori = kategori,
    lokasi = lokasi,
    deskripsi = deskripsi,
    pelapor = pelapor,
    tanggal = tanggal,
    // Minggu 8 Bagian 3: path berkas foto bukti (null kalau tidak ada foto).
    foto = foto,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses
        "Selesai" -> StatusLaporan.Selesai
        else -> StatusLaporan.Baru
    }
)

/**
 * Sumber data laporan offline-first (Bagian 3 No. 1).
 * Polanya sama seperti SumberTebenganOffline di proyek kelompok.
 *
 * Aturannya: layar SELALU membaca database (pantauSemua), tidak
 * pernah membaca jaringan langsung. Jaringan cuma dipakai segarkan()
 * untuk memperbarui isi database. Jadi saat tidak ada internet,
 * daftar terakhir tetap tampil — itulah offline-first.
 */
class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val jaringan: SumberLaporanJaringan = SumberLaporanJaringan()
) {
    private val q = db.laporanQueries

    /** Flow daftar laporan dari database; emit ulang tiap data berubah. */
    fun pantauSemua(): Flow<List<Laporan>> =
        q.semua().asFlow().mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    /**
     * Urutan BENAR segarkan() (lihat Bagian 3 No. 4):
     *  1) ambil dari jaringan dulu (jaringan.semua()),
     *  2) kalau berhasil, baru hapus isi lama + simpan yang baru
     *     dalam satu transaction,
     *  3) pantauSemua() otomatis memancarkan data baru ke layar.
     * Kalau langkah 1 gagal (misalnya mode pesawat), exception
     * dilempar dan database TIDAK disentuh — daftar lama tetap ada.
     */
    suspend fun segarkan() {
        val dariServer = jaringan.semua()
        withContext(Dispatchers.Default) {
            db.transaction {
                q.hapusSemua()
                dariServer.forEach { simpanLokal(it) }
            }
        }
    }

    /** Isi database saat ini (sekali baca, bukan Flow). */
    suspend fun semua(): List<Laporan> = pantauSemua().first()

    /** Simpan satu laporan ke database (dipakai form setelah POST). */
    fun simpan(laporan: Laporan) {
        simpanLokal(laporan)
    }

    /** Baca satu laporan dari database, null kalau id tidak ada. */
    fun ambil(id: Int): Laporan? =
        q.byId(id.toLong()).executeAsOneOrNull()?.keLaporan()

    /** Flow satu laporan dari database (dipakai DetailViewModel). */
    fun pantau(id: Int): Flow<Laporan?> =
        q.byId(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.Default)
            .map { it?.keLaporan() }

    private fun simpanLokal(l: Laporan) {
        q.simpan(
            l.id.toLong(), l.judul, l.kategori, l.lokasi,
            l.deskripsi, l.pelapor, l.tanggal, l.foto, l.status.label()
        )
    }
}
