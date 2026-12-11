plugins { id("com.android.application") }

android {
    namespace = "com.titanai.offline"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.titanai.offline"
        minSdk = 26
        targetSdk = 35
        versionCode = 35
        versionName = "8.4.0"
    }
    buildFeatures { buildConfig = true }
    packaging { jniLibs { useLegacyPackaging = true } }
}
