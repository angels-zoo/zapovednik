plugins {
    alias(libs.plugins.sangel.multiplatform.library)
    kotlin("plugin.serialization")
    id("kotlin-parcelize")
    id("kotlinx-serialization")

    alias(libs.plugins.ksp)
    id("de.jensklingenberg.ktorfit")

}

kotlin {
    sourceSets {
        androidMain.dependencies {
            implementation(libs.koin.android)
            implementation(libs.jetbrains.kotlinx.coroutines.android)
            implementation(libs.koin.logger.slf4j)
        }

        commonMain.dependencies {
            api(project(":shared:auth:contract"))
            implementation(project(":shared:common"))
            implementation(libs.androidx.datastore.preferences.core)

            implementation(libs.koin.core)

            implementation(libs.ktorfit.lib)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.auth)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.logback.core)
            api(libs.kotlinx.coroutines.core)

            implementation(libs.kable.core)
        }
    }
}


dependencies {
    add("kspCommonMainMetadata", libs.ktorfit.ksp)
    add("kspAndroid", libs.ktorfit.ksp)
    add("kspAndroid", libs.androidx.room.compiler)
}

tasks.matching { it.name == "kspDebugKotlinAndroid" || it.name == "kspReleaseKotlinAndroid" }.configureEach {
    dependsOn(tasks.named("kspCommonMainKotlinMetadata"))
}

android {
    namespace = "ru.sangel.auth.domain"
}
