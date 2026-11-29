plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.shipit.broken.profile"
    compileSdk = 37
    defaultConfig {
        minSdk = 29
    }
    buildFeatures {
        compose = true
    }
}

// Profile wants to show recent orders. Pass -PcloseCycle to add
// the edge that feature needs and watch Gradle refuse the graph.
val closeCycle = providers
    .gradleProperty("closeCycle")
    .isPresent

dependencies {
    if (closeCycle) {
        implementation(project(":broken:orders"))
    }
    val composeBom = "androidx.compose:compose-bom:2026.09.00"
    implementation(platform(composeBom))
    implementation("androidx.compose.material3:material3")
}
