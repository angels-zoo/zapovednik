plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")

    alias(libs.plugins.ksp)
    id("de.jensklingenberg.ktorfit")

}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())

    androidTarget()

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        androidMain.dependencies {
            implementation(libs.koin.android)
            implementation(libs.jetbrains.kotlinx.coroutines.android)
            implementation(libs.koin.logger.slf4j)
        }

        commonMain.dependencies {
            api(project(":shared:auth:contract"))
            implementation(project(":shared:common"))
            implementation(libs.androidx.datastore.preferences.core)

            implementation(libs.koin.core)

            implementation(libs.ktorfit.lib)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.auth)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.logback.core)
            api(libs.kotlinx.coroutines.core)

            implementation(libs.kable.core)
        }
    }
}


dependencies {
    add("kspCommonMainMetadata", "de.jensklingenberg.ktorfit:ktorfit-ksp:1.13.0")
    add("kspAndroid", "de.jensklingenberg.ktorfit:ktorfit-ksp:1.13.0")

    add("kspAndroid", libs.androidx.room.compiler)
}

android {
    namespace = "ru.sangel.auth.domain"
    compileSdk = libs.versions.targetSdk.get().toInt()

}
