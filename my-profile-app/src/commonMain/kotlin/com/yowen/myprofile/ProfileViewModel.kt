package com.yowen.myprofile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ===== Tugas Praktikum Minggu 4: ViewModel =====
// Pemilik state profil. `_uiState` private (hanya ViewModel boleh mengubah),
// `uiState` publik bertipe StateFlow (hanya bisa dibaca oleh layar).
class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    // ---- Edit profil (state hoisting: event naik, state turun) ----
    fun mulaiEdit() {
        val s = _uiState.value
        _uiState.update {
            it.copy(
                sedangEdit = true,
                draft = ProfilDraft(
                    nama = s.nama,
                    nim = s.nim,
                    prodi = s.prodi,
                    email = s.email,
                    telepon = s.telepon,
                    lokasi = s.lokasi
                )
            )
        }
    }

    fun ubahDraftNama(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(nama = teks)) }

    fun ubahDraftNim(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(nim = teks)) }

    fun ubahDraftProdi(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(prodi = teks)) }

    fun ubahDraftEmail(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(email = teks)) }

    fun ubahDraftTelepon(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(telepon = teks)) }

    fun ubahDraftLokasi(teks: String) =
        _uiState.update { it.copy(draft = it.draft.copy(lokasi = teks)) }

    // Simpan: salin draft ke data asli, lalu keluar dari mode edit.
    fun simpan() {
        _uiState.update {
            it.copy(
                nama = it.draft.nama.ifBlank { it.nama },
                nim = it.draft.nim.ifBlank { it.nim },
                prodi = it.draft.prodi.ifBlank { it.prodi },
                email = it.draft.email.ifBlank { it.email },
                telepon = it.draft.telepon.ifBlank { it.telepon },
                lokasi = it.draft.lokasi.ifBlank { it.lokasi },
                sedangEdit = false
            )
        }
    }

    // Batal: buang draft, keluar dari mode edit tanpa mengubah data.
    fun batal() = _uiState.update { it.copy(sedangEdit = false) }

    // ---- Dark mode ----
    fun ubahModeGelap(gelap: Boolean) =
        _uiState.update { it.copy(modeGelap = gelap) }
}
