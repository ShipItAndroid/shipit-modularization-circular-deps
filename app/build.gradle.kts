plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.shipit.demo"
    compileSdk = 37

    defaultConfig {
        applicationId = "dev.shipit.modularizationcirculardeps"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    flavorDimensions += "state"
    productFlavors {
        create("broken") {
            dimension = "state"
            applicationIdSuffix = ".broken"
            resValue("string", "app_name", "Modules (broken)")
        }
        create("fixed") {
            dimension = "state"
            applicationIdSuffix = ".fixed"
            resValue("string", "app_name", "Modules (fixed)")
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
        resValues = true
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.activity:activity-compose:1.13.0")

    "brokenImplementation"(project(":broken:profile"))
    "brokenImplementation"(project(":broken:cart"))
    "brokenImplementation"(project(":broken:checkout"))
    "brokenImplementation"(project(":broken:orders"))
    "brokenImplementation"(project(":broken:search"))

    "fixedImplementation"(project(":fixed:profile-api"))
    "fixedImplementation"(project(":fixed:profile-impl"))
    "fixedImplementation"(project(":fixed:cart-api"))
    "fixedImplementation"(project(":fixed:cart-impl"))
    "fixedImplementation"(project(":fixed:checkout-api"))
    "fixedImplementation"(project(":fixed:checkout-impl"))
    "fixedImplementation"(project(":fixed:orders-api"))
    "fixedImplementation"(project(":fixed:orders-impl"))
    "fixedImplementation"(project(":fixed:search-impl"))
}
