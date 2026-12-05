package com.yowen.laporkampus.data

import com.yowen.laporkampus.model.Laporan
import com.yowen.laporkampus.model.StatusLaporan

/**
 * Data contoh. Sengaja 10 laporan supaya daftar bisa di-scroll
 * (penting untuk uji restoreState di Bagian 2) dan id 7 mudah dikenali:
 * id 7 = "Atap bocor di Gedung E".
 */
val contohLaporan = listOf(
    Laporan(
        id = 1,
        judul = "Lampu jalan mati di depan GKU 1",
        kategori = "Fasilitas",
        lokasi = "Jl. Terusan Ryacudu, depan GKU 1",
        deskripsi = "Lampu jalan sudah mati tiga malam, jalan gelap saat pulang kuliah malam.",
        pelapor = "Yowen Daniel",
        tanggal = "01 Des 2026",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 2,
        judul = "AC rusak di Labtek 3",
        kategori = "Fasilitas",
        lokasi = "Labtek 3, Ruang 301",
        deskripsi = "AC hanya mengeluarkan angin panas sejak kemarin pagi.",
        pelapor = "Sinta",
        tanggal = "01 Des 2026",
        status = StatusLaporan.Diproses
    ),
    Laporan(
        id = 3,
        judul = "Jalan berlubang di depan gerbang utama",
        kategori = "Keamanan",
        lokasi = "Gerbang Utama ITERA",
        deskripsi = "Lubang cukup dalam, motor hampir terjatuh saat hujan.",
        pelapor = "Raka",
        tanggal = "02 Des 2026",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 4,
        judul = "WiFi lemah di perpustakaan",
        kategori = "IT / Jaringan",
        lokasi = "Perpustakaan ITERA, lantai 2",
        deskripsi = "Sinyal WiFi sering putus saat mengunduh jurnal.",
        pelapor = "Nadia",
        tanggal = "02 Des 2026",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 5,
        judul = "Kursi patah di GKU 2",
        kategori = "Fasilitas",
        lokasi = "GKU 2, Ruang 205",
        deskripsi = "Satu kursi patah kakinya, berbahaya kalau diduduki.",
        pelapor = "Fajar",
        tanggal = "03 Des 2026",
        status = StatusLaporan.Selesai
    ),
    Laporan(
        id = 6,
        judul = "Sampah menumpuk di kantin",
        kategori = "Kebersihan",
        lokasi = "Kantin pusat",
        deskripsi = "Tempat sampah penuh sejak kemarin, lalat mulai banyak.",
        pelapor = "Putri",
        tanggal = "03 Des 2026",
        status = StatusLaporan.Diproses
    ),
    Laporan(
        id = 7,
        judul = "Atap bocor di Gedung E",
        kategori = "Fasilitas",
        lokasi = "Gedung E, Ruang 102",
        deskripsi = "Air menetes ke ruang kuliah setiap hujan, lantai jadi licin.",
        pelapor = "Yowen Daniel",
        tanggal = "04 Des 2026",
        status = StatusLaporan.Diproses
    ),
    Laporan(
        id = 8,
        judul = "Toilet mampet di masjid kampus",
        kategori = "Kebersihan",
        lokasi = "Masjid kampus, toilet pria",
        deskripsi = "Satu toilet mampet dan air meluap ke lantai.",
        pelapor = "Hendra",
        tanggal = "04 Des 2026",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 9,
        judul = "Papan pengumuman rusak di GKU 3",
        kategori = "Fasilitas",
        lokasi = "GKU 3, lobi",
        deskripsi = "Kaca papan pengumuman retak dan pengumuman berjatuhan.",
        pelapor = "Citra",
        tanggal = "05 Des 2026",
        status = StatusLaporan.Baru
    ),
    Laporan(
        id = 10,
        judul = "Parkir motor tidak tertata di Labtek 1",
        kategori = "Keamanan",
        lokasi = "Parkir Labtek 1",
        deskripsi = "Motor parkir sembarangan dan menutup jalur pejalan kaki.",
        pelapor = "Galih",
        tanggal = "05 Des 2026",
        status = StatusLaporan.Baru
    )
)
