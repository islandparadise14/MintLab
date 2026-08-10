plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
    id("mintlab.feature.desktop")
    id("mintlab.feature.web")
}

kotlin {
    android { namespace = "com.mintlab.storybook.feature.home" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-storybook:feature-home:api"))
            api(project(":product-storybook:navigation:api"))
            implementation(project(":product-storybook:ui"))
        }
    }
}
