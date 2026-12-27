plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "id.whl.jalurbatubara"
    compileSdk = 34
    defaultConfig {
        applicationId = "id.whl.jalurbatubara"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    // Kunci tetap. Kalau berganti, HP menolak pembaruan aplikasi.
    signingConfigs {
        create("rilis") {
            storeFile = file(System.getenv("KUNCI_FILE") ?: "kunci.p12")
            storePassword = System.getenv("KUNCI_SANDI")
            keyAlias = "jalur"
            keyPassword = System.getenv("KUNCI_SANDI")
            storeType = "pkcs12"
        }
    }
    buildTypes { release { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("rilis") } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
