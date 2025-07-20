import com.android.build.gradle.internal.dsl.BaseAppModuleExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import ru.sangel.plugins.configureAndroidExtension
import java.io.File
import java.util.Properties

class SangelAndroidApplication : Plugin<Project> {

    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.application")
            apply(plugin = "org.jetbrains.kotlin.android")

            configureKotlinJvm()

            extensions.configure<BaseAppModuleExtension> {
                configureAndroidExtension()
                buildFeatures {
                    buildConfig = true
                }
                packaging {
                    resources {
                        excludes += "/META-INF/"
                        excludes += "/META-INF/{AL2.0,LGPL2.1,LICENSE.md,LICENSE-notice.md}"
                    }
                }

                signingConfigs {
                    register("release") {
                        val keystoreProperties = Properties()
                        val keystorePropsFile = file("keystore/keystore_config")

                        if (keystorePropsFile.exists()) {
                            file("keystore/keystore_config").inputStream().use { keystoreProperties.load(it) }

                            storeFile = file(keystoreProperties.getProperty("storeFile"))
                            storePassword = keystoreProperties.getProperty("storePassword")
                            keyAlias = keystoreProperties.getProperty("keyAlias")
                            keyPassword = keystoreProperties.getProperty("keyPassword")
                        } else {
                            storeFile = rootProject.file("keystore.jks")
                            storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
                            keyAlias = System.getenv("ANDROID_RELEASE_SIGN_KEY_ALIAS")
                            keyPassword = System.getenv("ANDROID_RELEASE_SIGN_KEY_PASSWORD")
                        }
                    }
                }

                testOptions {
                    reportDir = rootDir.path + "/reports"
                }

                buildTypes {
                    release {
                        isMinifyEnabled = true
                        isShrinkResources = true
                        proguardFiles("proguard-rules.pro")
                        signingConfig = signingConfigs.getByName("release")
                    }
                }
            }
        }
    }
}


fun Project.configureKotlinJvm() {
    extensions.configure<KotlinAndroidProjectExtension> {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
}
