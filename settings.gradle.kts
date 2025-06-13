enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Sangel"
include(":zaya")
include(":common")
include(":wolfpack")
include(":shared")
apply(from = "shared/settings-shared.gradle.kts")
