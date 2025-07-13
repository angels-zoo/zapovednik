plugins {
    `kotlin-dsl`
}

group = "ru.sangel.plugins"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        create("sangelAndroidApplication") {
            id = libs.plugins.sangel.android.application.get().pluginId
            implementationClass = "SangelAndroidApplication"
        }

        create("sangelMultiplatformLibrary") {
            id = libs.plugins.sangel.multiplatform.library.get().pluginId
            implementationClass = "SangelMultiplatformLibrary"
        }
    }
}
