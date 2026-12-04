package com.yowen.myprofile

// ===== Tugas Praktikum Minggu 4: MVVM =====
// Satu data class untuk seluruh state layar profil. Nilai bawaan adalah data
// Yowen Daniel (NIM 124140120), supaya tampilan awal tetap sama seperti minggu 3.

// Draft form edit: salinan sementara dari isian saat mode edit aktif.
// Dipisah dari data asli supaya tombol "Batal" bisa membuang perubahan.
data class ProfilDraft(
    val nama: String = "",
    val nim: String = "",
    val prodi: String = "",
    val email: String = "",
    val telepon: String = "",
    val lokasi: String = ""
)

data class ProfileUiState(
    // Data profil (satu-satunya sumber kebenaran)
    val nama: String = "Yowen Daniel",
    val nim: String = "124140120",
    val prodi: String = "Teknik Informatika",
    val kampus: String = "ITERA",
    val tentang: String = "Mahasiswa Teknik Informatika ITERA yang tertarik pada " +
        "pengembangan aplikasi mobile, khususnya Kotlin dan Compose Multiplatform.",
    val email: String = "yowen.124140120@student.itera.ac.id",
    val telepon: String = "+62 812-3456-7890",
    val lokasi: String = "Lampung Selatan, Indonesia",
    val keahlian: List<String> = listOf(
        "Kotlin", "Compose Multiplatform", "Android", "Git & GitHub", "C++"
    ),

    // Dark mode: disimpan di ViewModel (state, bukan UI lokal)
    val modeGelap: Boolean = false,

    // Mode edit + draft isian
    val sedangEdit: Boolean = false,
    val draft: ProfilDraft = ProfilDraft()
) {
    // Inisial nama (untuk avatar) dihitung, tidak disimpan — state seminimal mungkin.
    val inisial: String
        get() = nama.split(" ").mapNotNull { it.firstOrNull() }.joinToString("")
}
