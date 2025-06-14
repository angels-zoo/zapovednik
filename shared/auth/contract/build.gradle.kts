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
        val androidMain by getting {}
        val commonMain by getting {
            dependencies {
                implementation(libs.kotlinx.serialization.json)
            }
        }
    }
}

android {
    namespace = "ru.sangel.auth.contract"
    compileSdk = libs.versions.targetSdk.get().toInt()



    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

