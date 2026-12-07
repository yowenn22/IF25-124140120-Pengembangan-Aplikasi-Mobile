package com.yowen.laporkampus.data

/**
 * Arti kode status HTTP, berdasarkan angka ratusannya.
 *
 * Cabang 3xx (baru di Minggu 6) ada di tengah: 301 adalah
 * "Moved Permanently" — alamat lama dipindah permanen ke alamat baru,
 * jadi client harus membuka alamat yang ada di header Location.
 * Cabang ini harus ditulis SEBELUM "in 300..399", karena when
 * di Kotlin memakai cabang pertama yang cocok.
 */
fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> when (kode) {
        200 -> "200 OK — permintaan berhasil."
        201 -> "201 Created — data baru berhasil dibuat."
        204 -> "204 No Content — berhasil, tapi tidak ada body balasan."
        else -> "2xx Berhasil — permintaan berhasil."
    }
    301 -> "301 Moved Permanently — alamat lama dipindah permanen, " +
        "buka alamat baru di header Location."
    302 -> "302 Found — alamat sementara dialihkan, buka alamat di header Location."
    304 -> "304 Not Modified — data tidak berubah, pakai cache saja."
    in 300..399 -> "3xx Dialihkan — buka alamat baru di header Location."
    in 400..499 -> when (kode) {
        400 -> "400 Bad Request — data yang dikirim tidak valid."
        401 -> "401 Unauthorized — belum login."
        403 -> "403 Forbidden — tidak diizinkan."
        404 -> "404 Not Found — data dengan id itu tidak ada."
        else -> "4xx Kesalahan client — periksa permintaan."
    }
    in 500..599 -> "5xx Kesalahan server — server sedang bermasalah."
    else -> "Kode status tidak dikenal: $kode"
}
