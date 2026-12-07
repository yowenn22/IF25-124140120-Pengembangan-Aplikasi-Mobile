package com.yowen.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Satu-satunya tempat HttpClient dibuat (pola yang sama seperti
 * buatClient() di proyek kelompok TebenganKampus dan Hands-on P6).
 *
 * Engine-nya tidak ditulis di sini: engine dipilih dari dependensi
 * tiap source set — ktor-client-android di androidMain dan
 * ktor-client-cio di desktopMain. Kalau salah satu engine lupa
 * dipasang, errornya: "IllegalStateException: no client engine found".
 *
 * expectSuccess = true artinya kode 4xx/5xx langsung dilempar sebagai
 * exception (ClientRequestException / ServerResponseException), jadi
 * pesanUntuk() di Pesan.kt bisa memetakan kode statusnya.
 */
fun buatClient() = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000
    }
    expectSuccess = true
}
