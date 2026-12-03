package com.yowen.myprofile

import android.os.Build

// actual di Android: menerapkan contract dari commonMain dengan nilai khusus Android
actual fun getPlatformName(): String = "Android (API ${Build.VERSION.SDK_INT})"
