plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.shipit.broken.orders"
    compileSdk = 37
    defaultConfig {
        minSdk = 29
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    api(project(":broken:checkout"))
    val composeBom = "androidx.compose:compose-bom:2026.09.00"
    implementation(platform(composeBom))
    implementation("androidx.compose.material3:material3")
}
