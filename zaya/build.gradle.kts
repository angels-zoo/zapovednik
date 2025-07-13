plugins {
    kotlin("plugin.serialization")
    id("com.google.devtools.ksp")
    alias(libs.plugins.googleGmsGoogleServices)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.googleFirebaseCrashlytics)
    alias(libs.plugins.googleFirebaseFirebasePerf)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.sangel.android.application)
}

android {
    namespace = "ru.sangel.zaya"
    defaultConfig {
        applicationId = "ru.sangel.zaya"
    }
    buildFeatures {
        buildConfig = true
        viewBinding = true
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false

            isShrinkResources = false

            proguardFiles("proguard-rules.pro")
        }
    }
    dependencies {
        implementation(projects.shared.auth.domain)
        implementation(projects.shared.common)
        implementation(projects.shared.zaya)
        implementation(projects.shared.auth.ui)
        implementation(project(":shared:common-ui"))
        implementation(platform(libs.androidx.compose.bom))

        implementation(libs.compose.ui)
        implementation(libs.compose.ui.tooling.preview)
        implementation(libs.compose.material3)
        implementation(libs.androidx.activity.compose)
        debugImplementation(libs.compose.ui.tooling)

        implementation(libs.decompose)
        implementation(libs.decompose.extensions.compose)
        implementation(libs.lottie.compose)
        implementation(libs.coil.compose)

        implementation(libs.koin.core)
        implementation(libs.koin.androidx.compose)
        implementation(libs.androidx.ui.viewbinding)

        implementation(libs.maps.mobile)

        implementation(libs.accompanist.permissions)

        implementation(libs.kable.core)

        implementation(libs.kotlinx.coroutines.test)

        implementation(libs.koin.test.junit5)
        implementation(libs.koin.test)
        implementation(libs.koin.test.junit4)

        implementation(libs.kotlin.test)
        androidTestImplementation(platform(libs.androidx.compose.bom))
        androidTestImplementation(libs.androidx.junit)
        androidTestImplementation(libs.androidx.espresso.core)
        androidTestImplementation(libs.androidx.ui.test.junit4)

        implementation(libs.androidx.glance.appwidget)
        implementation(libs.androidx.glance)
        implementation(libs.androidx.glance.material3)
        implementation(libs.androidx.glance.preview)

    }
}
dependencies {
    implementation(libs.androidx.junit)
    implementation(libs.androidx.rules)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.perf)
    implementation(libs.firebase.auth)
}
