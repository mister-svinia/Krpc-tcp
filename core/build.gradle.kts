import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.krpc)
}

kotlin {
    jvm()

    sourceSets {
        commonMain {
            dependencies {
                api(libs.krpc.core)
                api(libs.ktor.network)
            }
        }
    }
}
