package com.yowen.laporkampus.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import kotlinx.serialization.Serializable

// ---- Lima rute bertipe (Bagian 1) ----
// @Serializable wajib: Navigation Compose bertipe mengubah objek rute ini
// menjadi string route (dan sebaliknya) lewat kotlinx.serialization.
// Tanpa anotasi ini proyek TETAP BISA DI-BUILD, tetapi aplikasi crash saat start.
@Serializable
object RuteDaftar

@Serializable
data class RuteDetail(val id: Int)

@Serializable
object RuteForm

@Serializable
object RuteAsisten

@Serializable
object RutePeta

@Serializable
object RuteProfil

// ---- Menu bawah: tiga tab (Bagian 2) ----
// RuteForm dan RuteDetail BUKAN tab: Form dibuka dari FAB, Detail dibuka
// dari kartu di daftar. Keduanya tetap ada di NavHost, tapi tidak ada di
// NavigationBar.
data class Tab(val label: String, val ikon: ImageVector, val rute: Any)

val TAB = listOf(
    Tab("Daftar", Icons.Default.Home, RuteDaftar),
    Tab("Peta", Icons.Default.Place, RutePeta),
    Tab("Profil", Icons.Default.Person, RuteProfil)
)

/**
 * Pindah tab tanpa menumpuk back stack (Bagian 2).
 *
 * - popUpTo(startDestination) { saveState = true }:
 *   buang semua layar di atas layar pertama, tapi simpan state-nya.
 * - launchSingleTop = true:
 *   kalau tab yang dituju sudah di paling atas, jangan buat salinan baru.
 * - restoreState = true:
 *   kembalikan state tab yang tadi disimpan (misalnya posisi scroll).
 *
 * Ketiganya harus berpasangan: saveState tanpa restoreState berarti
 * state disimpan tapi tidak pernah dipakai lagi.
 */
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
