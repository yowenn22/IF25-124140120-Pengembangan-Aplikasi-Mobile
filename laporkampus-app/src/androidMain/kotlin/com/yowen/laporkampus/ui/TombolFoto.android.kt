package com.yowen.laporkampus.ui

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Environment
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Tombol "Ambil foto bukti", implementasi Android (Minggu 8 Bagian 3).
 *
 * Alurnya (pola yang sama seperti di Hands-on P8, tapi di sini memakai
 * API request permission yang asli, bukan simulasi):
 *  1) Cek izin dulu dengan ContextCompat.checkSelfPermission.
 *     Kalau sudah diizinkan, langsung buka kamera.
 *  2) Kalau belum, minta izin lewat launcher RequestPermission.
 *     Diizinkan -> buka kamera. Ditolak sekali -> tampil penjelasan
 *     dan tombol bisa ditekan lagi. Ditolak dua kali (permanen) ->
 *     sistem tidak menampilkan dialog lagi, tampil tombol
 *     "Buka Pengaturan" (lihat Bagian 3 No. 3).
 *  3) Kamera dibuka lewat launcher TakePicture dengan Uri dari
 *     FileProvider. Foto disimpan sebagai berkas di folder
 *     Pictures/bukti/ (getExternalFilesDir), dan path berkasnya
 *     (bukan Uri content://) yang dikirim ke ViewModel lewat
 *     onFotoDiambil — path itulah yang disimpan di database
 *     (konsisten dengan Minggu 7: foto = berkas, path di DB).
 *
 * Cara membedakan "ditolak sekali" dan "ditolak dua kali":
 * ActivityCompat.shouldShowRequestPermissionRationale() mengembalikan
 * true kalau pengguna menolak sekali (dialog masih boleh ditampilkan
 * lagi), dan false kalau pengguna menolak dua kali / mencentang
 * "jangan tanya lagi" (ditolak permanen). Callback ini baru dipanggil
 * SETELAH kita pernah meminta izin, jadi false di sini artinya
 * permanen — bukan "belum pernah diminta".
 */
@Composable
actual fun TombolFoto(
    fotoSaatIni: String?,
    onFotoDiambil: (String) -> Unit,
    onFotoDihapus: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity

    // Berkas foto yang sedang dibuat — disimpan di sini supaya callback
    // TakePicture tahu path mana yang harus dilaporkan ke ViewModel.
    var berkasFoto by remember { mutableStateOf<File?>(null) }
    // true kalau izin ditolak permanen — tombol "Buka Pengaturan" muncul.
    var ditolakPermanen by remember { mutableStateOf(false) }
    var pesan by remember { mutableStateOf<String?>(null) }

    /** Buat berkas foto baru dan kembalikan Uri content:// untuk kamera. */
    fun siapkanFoto(): Uri {
        val nama = "bukti_" +
            SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date()) +
            ".jpg"
        val folder = File(
            context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),
            "bukti"
        )
        if (!folder.exists()) folder.mkdirs()
        val berkas = File(folder, nama)
        berkasFoto = berkas
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            berkas
        )
    }

    // Launcher kamera: TakePicture(true) = foto berhasil disimpan ke
    // Uri yang kita siapkan; false = pengguna membatalkan kamera.
    val ambilFoto = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { berhasil ->
        if (berhasil) {
            // Simpan PATH berkas (mis. .../Pictures/bukti/bukti_20261208_021500.jpg),
            // bukan Uri content:// — path lebih tahan lama untuk disimpan
            // di database dan dibaca lagi saat Detail dibuka.
            berkasFoto?.let { onFotoDiambil(it.absolutePath) }
            pesan = null
        } else {
            pesan = "Foto dibatalkan."
        }
    }

    // Launcher izin: true = diizinkan, langsung buka kamera.
    // false = ditolak — bedakan sekali vs permanen lewat
    // shouldShowRequestPermissionRationale (lihat penjelasan di atas).
    val mintaIzin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) {
            ditolakPermanen = false
            pesan = null
            ambilFoto.launch(siapkanFoto())
        } else {
            val bolehTanyaLagi = activity?.let {
                ActivityCompat.shouldShowRequestPermissionRationale(
                    it,
                    Manifest.permission.CAMERA
                )
            } ?: false
            if (bolehTanyaLagi) {
                // Jalur "ditolak sekali": dialog masih boleh muncul lagi,
                // jadi cukup tampilkan penjelasan — pengguna tinggal tekan
                // tombol foto lagi.
                pesan = "Izin kamera ditolak. Foto bukti butuh kamera — " +
                    "tekan \"Ambil foto bukti\" lagi untuk mencoba."
            } else {
                // Jalur "ditolak dua kali": sistem tidak akan menampilkan
                // dialog lagi. Satu-satunya jalan adalah Pengaturan.
                ditolakPermanen = true
                pesan = "Izin kamera ditolak permanen. Aktifkan lewat " +
                    "Pengaturan aplikasi."
            }
        }
    }

    /** Dipanggil saat tombol "Ambil foto bukti" ditekan. */
    fun tekanTombolFoto() {
        pesan = null
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            ambilFoto.launch(siapkanFoto())
        } else {
            mintaIzin.launch(Manifest.permission.CAMERA)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = ::tekanTombolFoto,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (fotoSaatIni == null) "Ambil foto bukti" else "Ambil ulang foto bukti")
        }
        // Nama berkas foto yang sudah diambil (bukan path lengkap,
        // supaya tidak terlalu panjang di layar).
        fotoSaatIni?.let { path ->
            Text("Foto tersimpan: ${path.substringAfterLast("/")}")
            TextButton(onClick = {
                onFotoDihapus()
                pesan = null
            }) {
                Text("Hapus foto")
            }
        }
        // Pesan penjelasan muncul setelah ditolak sekali / permanen.
        pesan?.let { Text(it, color = Color.Red) }
        // Bagian 3 No. 3: tombol ini HANYA muncul kalau izin ditolak
        // permanen (dua kali). Menekan tombol ini membuka halaman
        // detail aplikasi di Pengaturan, tempat pengguna bisa
        // mengaktifkan izin kamera secara manual.
        if (ditolakPermanen) {
            OutlinedButton(
                onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null)
                    )
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buka Pengaturan")
            }
        }
    }
}
