plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.nazir.wifimotion"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.nazir.wifimotion"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
