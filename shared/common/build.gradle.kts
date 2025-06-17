plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")

    alias(libs.plugins.ksp)
    id("de.jensklingenberg.ktorfit")

    alias(libs.plugins.room)
    alias(libs.plugins.googleGmsGoogleServices)

    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.jetbrainsCompose)
}
kotlin {

    jvmToolchain(libs.versions.jdk.get().toInt())

    androidTarget()

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            implementation(project(":shared:auth:contract"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.uiToolingPreview)

            implementation(libs.decompose)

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

            implementation(libs.androidx.room.runtime)
            implementation(libs.sqlite.bundled)
            implementation(libs.sqlite)
        }
        androidMain.dependencies {
            implementation(libs.koin.android)
            api(libs.androidx.startup)
            implementation(libs.maps.mobile)
            implementation(libs.jetbrains.kotlinx.coroutines.android)
            implementation(libs.firebase.analytics)
            implementation(libs.koin.logger.slf4j)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.mockito.core)
            implementation(libs.mockito.kotlin)
        }
        androidUnitTest.dependencies {
            implementation(libs.koin.test.junit5)
            implementation(libs.koin.test)
            implementation(libs.koin.test.junit4)
        }
        androidNativeTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.koin.test.junit5)
            implementation(libs.koin.test)
            implementation(libs.koin.test.junit4)
        }
    }
}

android {
    namespace = "ru.sangel.zaya.common"
    compileSdk = 34
    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.firebase.messaging)
    implementation(libs.firebase.config)
    add("kspCommonMainMetadata", "de.jensklingenberg.ktorfit:ktorfit-ksp:1.13.0")
    add("ksp", "de.jensklingenberg.ktorfit:ktorfit-ksp:1.13.0")

    add("kspAndroid", libs.androidx.room.compiler)
}

room {
    schemaDirectory("$projectDir/schemas")
}
