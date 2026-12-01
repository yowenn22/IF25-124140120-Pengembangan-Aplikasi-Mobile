# IF25-124140120 — Pengembangan Aplikasi Mobile

Repository latihan mata kuliah **Pengembangan Aplikasi Mobile (IF25-22017)** — ITERA.
Dibuat dengan **Kotlin Multiplatform (KMP)** + **Compose Multiplatform**.

## Tugas Praktikum Minggu 1

Ubah Hello World bawaan proyek KMP menjadi:

- **"Halo, Yowen Daniel!"**
- **NIM: 124140120**
- **Nama platform** (memakai pola `expect` / `actual`)

| Data | Isi |
|---|---|
| Nama | Yowen Daniel |
| NIM | 124140120 |
| Target yang dijalankan | Android (emulator Pixel 7) |
| Tautan commit | (tempel tautan commit Anda di sini setelah push) |

## Tangkapan Layar Aplikasi

Aplikasi berjalan di emulator **Pixel 7 (Android API 37)**:

![Tangkapan layar aplikasi Halo KMP di emulator Android](docs/screenshot-halo-kmp-android.png)

## Struktur kode `expect` / `actual`

```
composeApp/src/
├── commonMain/kotlin/com/yowen/halokmp/
│   ├── App.kt              # UI berbagi (Halo, NIM, nama platform)
│   └── Platform.kt         # expect fun getPlatformName()
├── androidMain/kotlin/com/yowen/halokmp/
│   ├── MainActivity.kt     # entry point Android
│   └── Platform.android.kt # actual fun getPlatformName() -> "Android (API ...)"
└── desktopMain/kotlin/com/yowen/halokmp/
    ├── Main.kt             # entry point Desktop (JVM)
    └── Platform.desktop.kt # actual fun getPlatformName() -> "Desktop (JVM)"
```

## Cara menjalankan

### Android (emulator)
1. Buka folder ini di **Android Studio** (`File > Open`), tunggu Gradle sync selesai.
2. Pilih run configuration `composeApp`, pilih emulator **Pixel 7**, klik ▶️.
3. Atau dari terminal: `./gradlew :composeApp:installDebug`

### Desktop (Windows) — opsional, paling cepat
`./gradlew :composeApp:run` → aplikasi muncul di jendela Windows.

## Teknologi

- Kotlin `2.1.21`
- Compose Multiplatform `1.7.3`
- Android Gradle Plugin `8.9.2`
- Gradle `8.11.1`
