plugins {
    alias(libs.plugins.android.application)
    // Đọc file app/google-services.json (tải từ Firebase Console) để cấu hình Firebase
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.example.btl"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.btl"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.recyclerview)

    // Firebase: BoM quản lý phiên bản chung
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)      // Đăng nhập Email/Mật khẩu
    implementation(libs.firebase.firestore) // Bảng xếp hạng trực tuyến

    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}