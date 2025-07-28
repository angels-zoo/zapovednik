plugins {
    alias(libs.plugins.sangel.multiplatform.library)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.ktorfit)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.jetbrainsCompose)
}
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.shared.core)
            implementation(projects.shared.coreUi)
            implementation(projects.shared.auth.ui)
            implementation(projects.shared.auth.domain)

            implementation(libs.koin.core)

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

            implementation(libs.androidx.datastore.preferences.core)
            implementation(libs.ktorfit.lib)
        }
        androidMain.dependencies {
            implementation(libs.koin.android)
        }
    }
}

android {
    namespace = "ru.sangel.wolfpack"
}
