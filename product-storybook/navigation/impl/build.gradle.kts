plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
    id("mintlab.feature.desktop")
    id("mintlab.feature.web")
}

kotlin {
    android { namespace = "com.mintlab.storybook.navigation" }
    sourceSets {
        commonMain.dependencies {
            api(project(":product-storybook:navigation:api"))
            implementation(libs.navigation3.ui)
        }
    }
}
