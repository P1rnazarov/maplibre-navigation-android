plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

kotlin {
    jvmToolchain(17)

    androidTarget()

    // iosX64 (Intel-симулятор) не поддерживается maplibre-compose 0.13.0 — оставляем
    // устройство (iosArm64) и симулятор Apple Silicon (iosSimulatorArm64).
    listOf(iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "libnavigation-ui-compose"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(project(":maplibre-navigation-core"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)

            implementation(libs.androidx.lifecycle.viewmodel.compose.mp)
            implementation(libs.maplibre.compose)
        }
    }
}

android {
    namespace = "org.maplibre.navigation.ui.compose"

    defaultConfig {
        // maplibre-compose 0.13.0 требует compileSdk 36+
        compileSdk = 36
        minSdk = 23
    }

    buildFeatures {
        buildConfig = false
    }
}
