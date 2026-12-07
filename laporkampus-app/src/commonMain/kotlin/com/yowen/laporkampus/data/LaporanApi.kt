package com.yowen.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

/**
 * Kelas Api untuk LaporKampus (pola yang sama seperti TebenganApi di
 * proyek kelompok). Semua fungsi suspend karena request jaringan
 * tidak boleh jalan di thread UI.
 *
 * Catatan: JSONPlaceholder itu API palsu untuk belajar — POST di sini
 * selalu mengembalikan id 101 dan datanya tidak benar-benar tersimpan
 * di server. Jadi kirim() di SumberLaporanJaringan tetap menyimpan
 * salinan lokal supaya Detail laporan baru bisa dibuka.
 */
class LaporanApi(
    private val client: HttpClient,
    private val baseUrl: String = "https://jsonplaceholder.typicode.com"
) {
    /** GET semua laporan: GET /posts -> 200, List<LaporanDto>. */
    suspend fun semua(): List<LaporanDto> =
        client.get("$baseUrl/posts").body()

    /** GET satu laporan: GET /posts/{id} -> 200, atau 404 kalau id tidak ada. */
    suspend fun ambil(id: Int): LaporanDto =
        client.get("$baseUrl/posts/$id").body()

    /** POST laporan baru: POST /posts -> 201, LaporanDto hasil kiriman. */
    suspend fun kirim(baru: LaporanDto): LaporanDto =
        client.post("$baseUrl/posts") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}
