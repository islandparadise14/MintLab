plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
    id("mintlab.feature.desktop")
    id("mintlab.feature.web")
}

kotlin {
    android { namespace = "com.mintlab.storybook.feature.detail" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-storybook:feature-detail:api"))
            api(project(":product-storybook:navigation:api"))
            implementation(project(":product-storybook:ui"))
        }
    }
}
