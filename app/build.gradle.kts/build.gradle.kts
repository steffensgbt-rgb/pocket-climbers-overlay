
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "de.pocketclimbers.overlay"
    compileSdk = 35

    defaultConfig {
        applicationId = "de.pocketclimbers.overlay"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.5.0"
    }
}
