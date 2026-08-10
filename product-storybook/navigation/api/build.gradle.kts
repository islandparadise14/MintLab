plugins {
    id("mintlab.api")
    id("org.jetbrains.kotlin.plugin.serialization")
}

kotlin {
    android { namespace = "com.mintlab.storybook.navigation.api" }
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.serialization.json)
            api(libs.navigation3.ui)
        }
    }
}
