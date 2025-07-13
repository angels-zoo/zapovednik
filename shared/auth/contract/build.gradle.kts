plugins {
    alias(libs.plugins.sangel.multiplatform.library)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")
}
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
        }
    }
}

android {
    namespace = "ru.sangel.auth.contract"
}

