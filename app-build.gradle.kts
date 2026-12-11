plugins {
    id("com.android.application")
}

android {
    namespace = "com.web2app.builder"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.web2app.builder"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
