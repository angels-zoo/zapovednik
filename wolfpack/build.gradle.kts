plugins {
    kotlin("plugin.serialization")
    id("com.google.devtools.ksp")
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.sangel.android.application)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "ru.sangel.wolfpack"
    defaultConfig {
        applicationId = "ru.sangel.wolfpack"
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(projects.shared.wolfpack)
    implementation(projects.shared.wolfpackSettings)
    implementation(projects.shared.core)
    implementation(projects.shared.coreUi)
    implementation(projects.shared.auth.domain)
    implementation(projects.shared.auth.ui)

    implementation(libs.decompose)
    implementation(libs.decompose.extensions.compose)

    implementation(libs.koin.core)
    implementation(libs.koin.androidx.compose)
    implementation(libs.androidx.ui.viewbinding)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.compose.ui.tooling)
}
