package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan
import com.yowen.laporkampus.model.StatusLaporan
import kotlinx.serialization.Serializable

/**
 * DTO untuk satu item dari JSONPlaceholder /posts.
 * Bentuk JSON-nya persis seperti ini:
 *   {"userId": 1, "id": 1, "title": "sunt aut facere ...", "body": "quia et suscipit ..."}
 * Nama field di sini sama persis dengan nama field JSON, jadi tidak perlu
 * @SerialName. Kalau namanya beda, baru pakai @SerialName("nama_json").
 */
@Serializable
data class LaporanDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

/**
 * DTO -> model aplikasi. Pemetaan yang dipakai:
 *   title  -> judul, body -> deskripsi, userId -> pelapor ("Pengguna 1").
 * JSONPlaceholder tidak punya kategori, lokasi, tanggal, dan status,
 * jadi diisi nilai default: kategori "Lainnya", lokasi "JSONPlaceholder",
 * tanggal "05 Des 2026", status Baru.
 */
fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = title,
    kategori = "Lainnya",
    lokasi = "JSONPlaceholder",
    deskripsi = body,
    pelapor = "Pengguna $userId",
    tanggal = "05 Des 2026",
    status = StatusLaporan.Baru
)

/** Model aplikasi -> DTO, dipakai saat POST (kirim laporan baru). */
fun Laporan.keDto() = LaporanDto(
    userId = pelapor.filter { it.isDigit() }.toIntOrNull() ?: 1,
    id = id,
    title = judul,
    body = deskripsi
)
