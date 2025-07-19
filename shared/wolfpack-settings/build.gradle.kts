plugins {
    alias(libs.plugins.sangel.multiplatform.library)
    id("kotlinx-serialization")
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.jetbrainsCompose)
}
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(project(":shared:common"))
            implementation(project(":shared:common-ui"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.uiToolingPreview)
            implementation(compose.components.resources)
            implementation(libs.material.icons.core)

            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.coroutines.core)

            implementation(libs.decompose)
            implementation(libs.decompose.extensions.compose)
        }
    }
}

android {
    namespace = "ru.sangel.wolfpack.settings"
}