plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.shipit.fixed.profile.impl"
    compileSdk = 37
    defaultConfig {
        minSdk = 29
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // Profile can now read orders: both edges point at small
    // api modules, so there is no cycle to close.
    implementation(project(":fixed:profile-api"))
    implementation(project(":fixed:orders-api"))
    val composeBom = "androidx.compose:compose-bom:2026.09.00"
    implementation(platform(composeBom))
    implementation("androidx.compose.material3:material3")
}
