package com.yowen.laporkampus.ai

import com.yowen.laporkampus.model.Laporan
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

// Nama model dicocokkan dengan halaman structured output di ai.google.dev
// (Bagian 2 No. 3, dicek 8 Des 2026): "Gemini 3.5 Flash-Lite" tercantum
// sebagai model yang mendukung structured output, jadi nama REST-nya
// gemini-3.5-flash-lite. Kelompok memakai nama yang sama di AsistenGemini.
const val MODEL_GEMINI = "gemini-3.5-flash-lite"
const val ALAMAT_GEMINI = "https://generativelanguage.googleapis.com/v1beta"

private val JSON_AI = Json {
    ignoreUnknownKeys = true
    encodeDefaults = true
    explicitNulls = false
}

fun buatClientAi() = HttpClient {
    install(HttpTimeout) { requestTimeoutMillis = 30_000 }
    expectSuccess = true
}

class JawabanAiRusak(pesan: String) : Exception(pesan)

// Implementasi asli: memanggil Gemini generateContent dengan structured
// output (responseMimeType application/json + responseSchema SKEMA_SARAN).
// Kunci API TIDAK ditulis di sini — kunci disuntik dari luar lewat
// konstruktor, dibaca dari local.properties / BuildConfig (Bagian 2 No. 1).
class AsistenGemini(
    private val kunci: String,
    private val client: HttpClient = buatClientAi(),
    private val model: String = MODEL_GEMINI,
    private val alamat: String = ALAMAT_GEMINI
) : Asisten {
    override val nama = "Gemini ($model)"

    override suspend fun sarankan(laporan: Laporan): Result<SaranLaporan> = try {
        val permintaan = GeminiRequest(
            systemInstruction = Konten(listOf(Bagian(INSTRUKSI_SISTEM))),
            contents = listOf(Konten(listOf(Bagian(susunPrompt(laporan))), role = "user")),
            generationConfig = KonfigurasiGenerasi(responseSchema = SKEMA_SARAN)
        )
        val mentah: String = client.post("$alamat/models/$model:generateContent") {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(JSON_AI.encodeToString(GeminiRequest.serializer(), permintaan))
        }.body()
        val jawaban = JSON_AI.decodeFromString<GeminiResponse>(mentah)
        val teks = jawaban.candidates.firstOrNull()?.content?.parts?.firstNotNullOfOrNull { it.text }
            ?: throw JawabanAiRusak("Jawaban AI kosong.")
        Result.success(JSON_AI.decodeFromString<SaranLaporan>(teks))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}

// Pesan error diubah jadi kalimat yang dimengerti pengguna, supaya layar
// menampilkan penjelasan, bukan stack trace.
fun pesanAsisten(e: Throwable): String = when (e) {
    is ClientRequestException -> when (e.response.status.value) {
        400 -> "Permintaan ke AI ditolak. Periksa nama model dan skema."
        401, 403 -> "Kunci API tidak valid atau belum diisi."
        429 -> "Kuota AI sedang habis. Coba lagi beberapa saat lagi."
        else -> "AI menolak permintaan (kode ${e.response.status.value})."
    }
    is ServerResponseException -> "Server AI sedang bermasalah. Coba lagi nanti."
    is SerializationException, is JawabanAiRusak -> "Jawaban AI tidak bisa dibaca."
    is IllegalStateException -> e.message ?: "Asisten tidak bisa dipakai."
    else -> "Tidak bisa terhubung ke AI. Periksa internet."
}
