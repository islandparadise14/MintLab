plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
}

kotlin {
    android { namespace = "com.mintlab.minttalk.navigation" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:navigation:api"))
        }
        androidMain.dependencies {
            implementation(libs.androidx.navigation.compose)
        }
    }
}
