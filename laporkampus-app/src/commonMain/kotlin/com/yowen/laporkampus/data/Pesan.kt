package com.yowen.laporkampus.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException

/**
 * Memetakan exception dari Ktor jadi pesan Bahasa Indonesia yang
 * bisa ditampilkan di layar (pola yang sama seperti pesanUntuk()
 * di proyek kelompok TebenganKampus).
 *
 * Kenapa pakai exception, bukan kode status mentah? Karena
 * buatClient() memakai expectSuccess = true, jadi kode 4xx/5xx
 * sudah dilempar Ktor sebagai exception sebelum sampai ke ViewModel.
 */
fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException ->
        "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException ->
        when (e.response.status.value) {
            404 -> "Laporan tidak ditemukan."
            400 -> "Data yang dikirim tidak valid."
            401 -> "Tidak diizinkan. Masuk lagi."
            403 -> "Tidak diizinkan mengakses data ini."
            else -> "Permintaan ditolak server."
        }
    is ServerResponseException ->
        "Server sedang bermasalah. Coba lagi nanti."
    else -> "Tidak ada koneksi internet. Periksa internet, lalu coba lagi."
}

fun Throwable.tidakDitemukan(): Boolean =
    this is ClientRequestException && response.status.value == 404
