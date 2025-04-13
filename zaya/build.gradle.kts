plugins {
    kotlin("plugin.serialization")
    id("com.google.devtools.ksp")
    alias(libs.plugins.googleGmsGoogleServices)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.googleFirebaseCrashlytics)
    alias(libs.plugins.googleFirebaseFirebasePerf)
}

fun getVersionCode() : Int {
    val tag = System.getenv("CI_COMMIT_TAG")
    val tagInts = tag?.replace(".", "")?.toIntOrNull() ?: return Int.MAX_VALUE
    return tagInts
}

fun getVersionName() : String {
    return System.getenv("CI_COMMIT_TAG") ?: "undefined"
}

android {
    namespace = "ru.sangel.zaya"
    compileSdk = 34
    defaultConfig {
        applicationId = "ru.sangel.zaya"
        minSdk = 26
        targetSdk = 34
        versionCode = getVersionCode()
        versionName = getVersionName()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        compose = true
        buildConfig = true
        viewBinding = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion =
            libs.versions.compose.compiler
                .get()
    }
    packaging {
        resources {
            excludes += "/META-INF/"
            excludes += "/META-INF/{AL2.0,LGPL2.1,LICENSE.md,LICENSE-notice.md}"
        }
    }
    buildTypes {
        getByName("debug") {
            resValue("bool", "FIREBASE_ANALYTICS_DEACTIVATED", "true")
            manifestPlaceholders["crashlyticsCollectionEnabled"] = "false"
        }
        getByName("release") {
            isMinifyEnabled = false

            isShrinkResources = false

            proguardFiles("proguard-rules.pro")
            manifestPlaceholders["crashlyticsCollectionEnabled"] = "true"
            resValue("bool", "FIREBASE_ANALYTICS_DEACTIVATED", "false")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = libs.versions.jdk.get()
    }
    dependencies {
        implementation(projects.shared)
        implementation(projects.map)
        implementation(projects.common)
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
