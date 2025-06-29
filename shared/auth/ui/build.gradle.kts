plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.jetbrainsCompose)
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())

    androidTarget()


    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(project(":shared:auth:domain"))
                implementation(project(":shared:common"))
                implementation(project(":shared:common-ui"))

                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.ui)
                implementation(compose.components.uiToolingPreview)

                implementation(libs.decompose)
                implementation(libs.decompose.extensions.compose)
                implementation(libs.coil.compose)
            }
        }
        androidMain.dependencies {
            implementation(libs.androidx.activity.compose)
        }

        val commonTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.kotlinx.coroutines.test)
                implementation(libs.koin.test.junit5)
                implementation(libs.koin.test)
                implementation(libs.koin.test.junit4)
                implementation(libs.mockito.core)
                implementation(libs.mockito.kotlin)
            }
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
    namespace = "ru.sangel.auth.ui"
    compileSdk = libs.versions.targetSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
    }

    dependencies {
        implementation(platform(libs.androidx.compose.bom))
        debugImplementation(libs.compose.ui.tooling)
    }
}
