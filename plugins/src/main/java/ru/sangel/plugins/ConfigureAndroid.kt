package ru.sangel.plugins

import com.android.build.gradle.LibraryExtension
import com.android.build.gradle.internal.dsl.BaseAppModuleExtension
import org.gradle.api.JavaVersion

private fun getVersionCode() : Int {
    val tag = System.getenv("CI_COMMIT_TAG")
    val tagInts = tag?.replace(".", "")?.toIntOrNull() ?: return Int.MAX_VALUE
    return tagInts
}

private fun getVersionName() : String {
    return System.getenv("CI_COMMIT_TAG") ?: "undefined"
}

fun BaseAppModuleExtension.configureAndroidExtension() {
    compileSdk = AndroidVersions.COMPILE_SDK
    defaultConfig {
        minSdk = AndroidVersions.MIN_SDK
        targetSdk = AndroidVersions.TARGET_SDK
        versionCode = getVersionCode()
        versionName = getVersionName()
        testInstrumentationRunner = AndroidVersions.TEST_INSTRUMENTATION_RUNNER
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
fun LibraryExtension.configureAndroidExtension() {
    compileSdk = AndroidVersions.COMPILE_SDK
    defaultConfig {
        minSdk = AndroidVersions.MIN_SDK
        testInstrumentationRunner = AndroidVersions.TEST_INSTRUMENTATION_RUNNER
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
