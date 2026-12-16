import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

/*
 * Stable signing: without a fixed keystore every CI run would sign with
 * a fresh debug key, so in-place updates would fail (uninstall needed).
 * The keystore is generated once by .github/workflows/generate-signing.yml.
 * Until it exists (first run), the default debug signing is used.
 */
val stableKeystore = file("androputty.keystore")

android {
    namespace = "at.freitag.androputty"
    compileSdk = 37

    if (stableKeystore.exists()) {
        signingConfigs {
            create("stable") {
                storeFile = stableKeystore
                storePassword = "androputty"
                keyAlias = "androputty"
                keyPassword = "androputty"
            }
        }
    }

    defaultConfig {
        applicationId = "at.freitag.androputty"
        minSdk = 37
        targetSdk = 37
        versionCode = 4
        versionName = "0.0.4"

        externalNativeBuild {
            cmake {
                arguments += "-DANDROID_STL=c++_shared"
            }
        }
    }

    buildTypes {
        debug {
            if (stableKeystore.exists()) {
                signingConfig = signingConfigs.getByName("stable")
            }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (stableKeystore.exists()) {
                signingConfig = signingConfigs.getByName("stable")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
    }
}

dependencies {
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    debugImplementation(libs.androidx.ui.tooling)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
