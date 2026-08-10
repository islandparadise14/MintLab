plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
    id("mintlab.inject")
}

kotlin {
    android { namespace = "com.mintlab.minttalk.navigation" }
    sourceSets {
        commonMain.dependencies {
            api(project(":product-mint-talk:client:navigation:api"))
            implementation(libs.navigation3.ui)
        }
    }
}
