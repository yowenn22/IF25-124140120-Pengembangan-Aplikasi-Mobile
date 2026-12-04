package com.yowen.myprofile

import androidx.compose.runtime.Composable

// Desktop tidak memiliki status bar sistem; tidak ada yang perlu diubah.
@Composable
actual fun SystemBarAppearance(darkTheme: Boolean) = Unit
