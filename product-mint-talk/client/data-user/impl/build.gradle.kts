plugins {
    id("mintlab.data")
    id("mintlab.data.android")
    id("mintlab.data.ios")
}

kotlin {
    android { namespace = "com.mintlab.minttalk.data.user" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:data-user:api"))
            implementation(project(":product-mint-talk:api-model:user"))
        }
    }
}
