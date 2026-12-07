package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yowen.laporkampus.db.LaporKampusDb
import com.yowen.laporkampus.model.Laporan

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

/**
 * Layar daftar, Minggu 7 (offline-first): tampilannya mengikuti
 * DaftarUiState (Memuat / Ada / Error / Kosong). Bedanya dengan
 * Minggu 6: data dibaca dari database, bukan dari jaringan langsung.
 * Kalau Ada dan luring = true, tampil pita "Offline — menampilkan
 * data terakhir" di bawah judul — polanya sama seperti pita offline
 * di proyek kelompok.
 */
@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    db: LaporKampusDb,
    vm: DaftarViewModel = viewModel { DaftarViewModel(db) }
) {
    val state by vm.uiState.collectAsState()
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan baru")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text(
                "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp)
            )
            when (val s = state) {
                DaftarUiState.Memuat -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Text(
                            "Mengambil laporan dari server",
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }
                is DaftarUiState.Ada -> {
                    Text(
                        "${s.semua.size} laporan, ketuk kartu untuk melihat detail",
                        color = Color.Gray,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    if (s.luring) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Offline — menampilkan data terakhir",
                                color = Color.Gray,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(onClick = vm::muat) { Text("Coba lagi") }
                        }
                    }
                    DaftarLaporan(
                        s.semua,
                        onPilih = { bukaDetail(it.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                is DaftarUiState.Error -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(s.pesan, textAlign = TextAlign.Center)
                        Button(onClick = vm::muat) { Text("Coba lagi") }
                    }
                }
                DaftarUiState.Kosong -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Belum ada laporan",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        }
    }
}
