plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Be explicit about the Kotlin JVM version
kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

android {
    compileSdk = 37
    namespace = "com.example.demoapp"

    defaultConfig {
        applicationId = "com.example.demoapp"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {

    // Kotlin extensions
    implementation("androidx.core:core-ktx:1.19.1")

    // Jetpack compose BOM
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))

    // Jetpack compose
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.ui:ui:1.12.1")
    implementation("androidx.compose.ui:ui-graphics:1.12.1")
    implementation("androidx.compose.material3:material3:1.5.0")

    // Custom tabs support
    implementation ("androidx.browser:browser:1.10.0")

    // ID token validation
    implementation ("org.bitbucket.b_c:jose4j:0.9.7")

    // API requests and JSON handling
    implementation ("com.squareup.okhttp3:okhttp:5.5.1")
    implementation ("com.google.code.gson:gson:2.15.0")
}