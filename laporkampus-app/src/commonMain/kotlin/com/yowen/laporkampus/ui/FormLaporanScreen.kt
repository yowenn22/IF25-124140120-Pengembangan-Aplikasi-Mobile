package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yowen.laporkampus.db.LaporKampusDb
import org.koin.compose.viewmodel.koinViewModel

val KATEGORI_LAPORAN = listOf("Fasilitas", "Kebersihan", "Keamanan", "IT / Jaringan", "Lainnya")

/**
 * Form laporan baru (Bagian 2 Minggu 5, diubah di Minggu 6 dan 7).
 *
 * @param selesai dipanggil SEKALI dengan id laporan yang baru tersimpan.
 *   App.kt memakai callback ini untuk pindah ke RuteDetail(idBaru).
 *   Di Minggu 6, selesai() hanya terpanggil kalau kirim ke server
 *   berhasil dan pesannya persis "Laporan terkirim" — lihat
 *   FormLaporanViewModel.simpan(). Kalau gagal, form tetap di tempat
 *   dan menampilkan pesanGagal di bawah tombol Simpan.
 *
 * Minggu 7: db dipakai FormLaporanViewModel untuk draf otomatis —
 * saat form dibuka, draf terakhir (kalau ada) langsung terisi;
 * setiap isian berubah, draf tersimpan otomatis setelah 500 ms.
 *
 * Minggu 8 Bagian 3: tombol "Ambil foto bukti" (TombolFoto,
 * expect/actual) ditambahkan di bawah kolom Deskripsi. Catatan jujur:
 * tombol ini TIDAK PERNAH ADA di kode sebelum Minggu 8 — grep
 * foto/kamera/camera/bukti di repo latihan hasilnya kosong. Jadi
 * Minggu 8 ini tombolnya benar-benar ditambahkan, bukan menggantikan
 * placeholder. Foto yang diambil disimpan sebagai berkas, path-nya
 * masuk ke ViewModel lewat vm.ubahFoto() dan ikut tersimpan di draf
 * dan di laporan (lihat FormLaporanViewModel).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormLaporanScreen(
    selesai: (Int) -> Unit,
    kembali: () -> Unit,
    bukaAsisten: () -> Unit = {},
    db: LaporKampusDb? = null,
    vm: FormLaporanViewModel = koinViewModel()
) {
    val state by vm.uiState.collectAsState()

    // LaunchedEffect: efek samping hanya saat idTersimpan BERUBAH.
    // Tanpa ini, memanggil selesai() langsung di badan Composable akan
    // terpanggil berulang-ulang setiap recomposition.
    // idTersimpan awalnya null -> let tidak jalan; setelah simpan berisi
    // id baru -> selesai(id) dipanggil satu kali.
    LaunchedEffect(state.idTersimpan) {
        state.idTersimpan?.let(selesai)
    }

    Column(
        Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }
        Text("Buat laporan baru", fontSize = 24.sp)
        KolomTeks("Judul laporan", state.judul, state.galatJudul, onValueChange = vm::ubahJudul)
        Text("Kategori")
        // FlowRow (bukan Row) supaya 5 chip bisa turun ke baris berikut,
        // tidak terpotong di layar sempit.
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            KATEGORI_LAPORAN.forEach { kategori ->
                FilterChip(
                    selected = state.kategori == kategori,
                    onClick = { vm.ubahKategori(kategori) },
                    label = { Text(kategori) }
                )
            }
        }
        KolomTeks(
            "Alamat / lokasi",
            state.lokasi,
            state.galatLokasi,
            onValueChange = vm::ubahLokasi
        )
        KolomTeks(
            "Deskripsi",
            state.deskripsi,
            state.galatDeskripsi,
            barisBanyak = true,
            onValueChange = vm::ubahDeskripsi
        )
        KolomTeks("Nama pelapor", state.pelapor, onValueChange = vm::ubahPelapor)
        Text("Tanggal: ${state.tanggal}")
        // Minggu 8 Bagian 3: tombol foto bukti. Di Android, tombol ini
        // meminta izin CAMERA lalu membuka kamera; di Desktop tombolnya
        // nonaktif (lihat TombolFoto.desktop.kt).
        TombolFoto(
            fotoSaatIni = state.fotoBukti,
            onFotoDiambil = vm::ubahFoto,
            onFotoDihapus = { vm.ubahFoto(null) }
        )
        Button(
            onClick = bukaAsisten,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Minta saran AI")
        }
        Button(
            onClick = vm::simpan,
            enabled = state.bisaSimpan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMenyimpan) "Menyimpan" else "Simpan laporan")
        }
        // Minggu 6: tampilkan pesan gagal kirim (misalnya tidak ada
        // internet), supaya pengguna tahu kenapa form tidak kembali.
        state.pesanGagal?.let { Text(it, color = Color.Red) }
    }
}
