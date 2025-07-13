enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    includeBuild("plugins")
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
    }
}

buildCache {
    remote<HttpBuildCache> {
        url = uri("http://192.168.0.4/cache")
        isAllowUntrustedServer = true
        isAllowInsecureProtocol = true
        isPush = true
        isEnabled = System.getenv("IS_CI") != null
    }
}

rootProject.name = "Sangel"
include(":zaya")
include(":wolfpack")
include(":shared")
apply(from = "shared/settings-shared.gradle.kts")
