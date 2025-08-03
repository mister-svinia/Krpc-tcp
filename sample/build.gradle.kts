plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.krpc)
}

kotlin {
    jvm()

    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":core"))
                implementation(project(":client"))
                implementation(project(":server"))
                implementation(libs.krpc.serialization.json)
            }
        }
    }
}
