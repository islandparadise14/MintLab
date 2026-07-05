plugins {
    id("mintlab.data")
    id("mintlab.data.android")
    id("mintlab.data.ios")
}

kotlin {
    android { namespace = "com.mintlab.minttalk.data.chat" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:data-chat:api"))
            implementation(project(":product-mint-talk:api-model:chat"))
        }
    }
}
