plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.audiolink.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.audiolink.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("org.webrtc:google-webrtc:1.0.32006")
}
