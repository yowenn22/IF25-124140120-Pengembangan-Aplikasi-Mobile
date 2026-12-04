package com.yowen.myprofile

import androidx.compose.runtime.Composable

/**
 * expect: mengatur warna ikon status bar/navigation bar sesuai tema aplikasi.
 * Di Android ikon harus gelap saat tema terang dan terang saat tema gelap;
 * target lain (desktop) tidak punya status bar sistem sehingga tidak melakukan apa-apa.
 */
@Composable
expect fun SystemBarAppearance(darkTheme: Boolean)
