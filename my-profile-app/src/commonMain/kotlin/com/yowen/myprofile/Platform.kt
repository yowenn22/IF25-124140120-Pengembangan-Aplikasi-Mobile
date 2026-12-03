package com.yowen.myprofile

/**
 * expect: deklarasi "kontrak" di kode bersama (commonMain).
 * Setiap target (Android, Desktop, dll.) wajib menyediakan implementation-nya
 * memakai keyword `actual` di source set masing-masing.
 */
expect fun getPlatformName(): String
