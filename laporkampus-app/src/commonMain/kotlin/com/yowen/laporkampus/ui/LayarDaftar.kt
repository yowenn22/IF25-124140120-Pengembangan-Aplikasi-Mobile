package com.yowen.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yowen.laporkampus.data.PenyimpananLaporan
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

@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val semua by PenyimpananLaporan.daftar.collectAsState()
    val tampil = semua.sortedBy { it.id }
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
            Text(
                "${tampil.size} laporan, ketuk kartu untuk melihat detail",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            DaftarLaporan(
                tampil,
                onPilih = { bukaDetail(it.id) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
