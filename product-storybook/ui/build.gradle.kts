plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
    id("mintlab.feature.desktop")
    id("mintlab.feature.web")
}

kotlin {
    android { namespace = "com.mintlab.storybook.ui" }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.components.resources)
        }
    }
}
