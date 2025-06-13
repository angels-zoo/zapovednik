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
        val commonMain by getting {
            dependencies {
                implementation(project(":shared:auth:domain"))
                implementation(project(":shared:common"))
                implementation(project(":common"))

                implementation(libs.decompose)
            }
        }
        androidMain.dependencies {
            implementation(libs.compose.ui)
            implementation(libs.compose.ui.tooling.preview)
            implementation(libs.compose.material3)
            implementation(libs.androidx.activity.compose)


            implementation(libs.decompose.extensions.compose)
            implementation(libs.coil.compose)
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

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion =
            libs.versions.compose.compiler
                .get()
    }

    dependencies {
        implementation(platform(libs.androidx.compose.bom))
        debugImplementation(libs.compose.ui.tooling)
    }
}
