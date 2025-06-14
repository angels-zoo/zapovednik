plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")

}
kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())

    androidTarget()

    sourceSets {
        androidMain.dependencies {
            implementation(libs.koin.android)
        }

        commonMain.dependencies {
            implementation(project(":shared:auth:domain"))
            implementation(project(":shared:auth:ui"))
            implementation(project(":shared:common"))

            implementation(libs.decompose)
            implementation(libs.koin.core)
            implementation(libs.koin.logger.slf4j)
            implementation(libs.androidx.datastore.preferences.core)
        }
    }

}

android {
    namespace = "ru.sangel.auth.ui"
    compileSdk = libs.versions.targetSdk.get().toInt()
}
