plugins {
    id("com.android.application")
}

// 서명 키는 저장소에 넣지 않고, GitHub Actions의 비밀값(환경 변수)으로만 받아요.
val keystoreFile: String? = System.getenv("KEYSTORE_FILE")

android {
    namespace = "com.flagmemory.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.flagmemory.app"
        minSdk = 26
        targetSdk = 36
        // Play에 올릴 때마다 versionCode를 1씩 올려야 해요
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        if (keystoreFile != null) {
            create("upload") {
                storeFile = file(keystoreFile)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (keystoreFile != null) signingConfig = signingConfigs.getByName("upload")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.activity:activity:1.10.1")
    implementation("androidx.core:core:1.16.0")
    implementation("androidx.webkit:webkit:1.14.0")
}
