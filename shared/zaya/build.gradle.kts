plugins {
    alias(libs.plugins.sangel.multiplatform.library)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")

}
kotlin {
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
            implementation(libs.androidx.datastore.preferences.core)
        }
    }

}

android {
    namespace = "ru.sangel.auth.ui"
}
