import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Modul LaporKampus — meniru pola my-profile-app (modul aplikasi mandiri),
// ditambah plugin serialization + dependensi Navigation Compose (Minggu 5),
// Ktor Client (Minggu 6), dan SQLDelight (Minggu 7).
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.sqlDelight)
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    jvm("desktop")

    sourceSets {
        val desktopMain by getting
        // Minggu 7: uji database desktop (LaporanDbUji) butuh kotlin-test.
        val desktopTest by getting
        val commonTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.kotlinx.coroutines.test)
                implementation(libs.compose.ui.test)
            }
        }

        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            // Minggu 8 Bagian 3: ContextCompat (cek izin kamera) dan
            // FileProvider (Uri untuk TakePicture).
            implementation(libs.androidx.core.ktx)
            // Engine Ktor untuk Android (Minggu 6).
            implementation(libs.ktor.client.android)
            // Driver SQLDelight untuk Android (Minggu 7).
            implementation(libs.sqldelight.android.driver)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel.compose)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(libs.kotlinx.coroutines.core)
            // Koin (Minggu 10): DI — koin-core + compose + viewmodel.
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.compose.materialIconsCore)
            implementation(libs.androidx.navigation.compose)
            implementation(libs.kotlinx.serialization.core)
            implementation(libs.kotlinx.serialization.json)
            // Ktor Client (Minggu 6): core + ContentNegotiation + JSON.
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            // SQLDelight (Minggu 7): runtime + Flow (asFlow/mapToList).
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines)
        }
        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            // Engine Ktor untuk Desktop (Minggu 6).
            implementation(libs.ktor.client.cio)
            // Driver SQLDelight untuk Desktop/JVM, JDBC SQLite (Minggu 7).
            implementation(libs.sqldelight.sqlite.driver)
        }
        desktopTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.koin.test)
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}

android {
    namespace = "com.yowen.laporkampus"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.yowen.laporkampus"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    sourceSets["main"].apply {
        manifest.srcFile("src/androidMain/AndroidManifest.xml")
        // Minggu 8 Bagian 3: file_paths.xml untuk FileProvider ada di
        // src/androidMain/res/xml/ — tanpa baris ini, @xml/file_paths
        // di manifest tidak ketemu dan build gagal.
        res.srcDirs("src/androidMain/res")
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

// SQLDelight (Minggu 7): dari file .sq di
// src/commonMain/sqldelight/ dibuat database LaporKampusDb di paket
// com.yowen.laporkampus.db. Task generate-nya:
//   ./gradlew :laporkampus-app:generateCommonMainLaporKampusDbInterface
sqldelight {
    databases {
        create("LaporKampusDb") {
            packageName.set("com.yowen.laporkampus.db")
        }
    }
}

compose.desktop {
    application {
        mainClass = "com.yowen.laporkampus.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Msi)
            packageName = "LaporKampus"
            packageVersion = "1.0.0"
        }
    }
}
