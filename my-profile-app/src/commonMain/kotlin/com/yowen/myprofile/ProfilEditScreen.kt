package com.yowen.myprofile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Form edit profil (STATELESS — state hoisting) =====
// Layar ini TIDAK menyimpan state apa pun. Nilai isian dikirim TURUN lewat
// parameter `draft`, dan setiap ketikan dilaporkan NAIK lewat `onUbah*`.
// State asli tetap dipegang ProfileViewModel (satu-satunya pemilik).
@Composable
fun ProfilEditScreen(
    draft: ProfilDraft,
    onUbahNama: (String) -> Unit,
    onUbahNim: (String) -> Unit,
    onUbahProdi: (String) -> Unit,
    onUbahEmail: (String) -> Unit,
    onUbahTelepon: (String) -> Unit,
    onUbahLokasi: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Profil")

        OutlinedTextField(
            value = draft.nama,
            onValueChange = onUbahNama,
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = draft.nim,
            onValueChange = onUbahNim,
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = draft.prodi,
            onValueChange = onUbahProdi,
            label = { Text("Program Studi") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = draft.email,
            onValueChange = onUbahEmail,
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = draft.telepon,
            onValueChange = onUbahTelepon,
            label = { Text("Telepon") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = draft.lokasi,
            onValueChange = onUbahLokasi,
            label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onSimpan) { Text("Simpan") }
            OutlinedButton(onClick = onBatal) { Text("Batal") }
        }
    }
}
