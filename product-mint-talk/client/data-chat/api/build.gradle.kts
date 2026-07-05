plugins {
    id("mintlab.api")
}

kotlin {
    android {
        namespace = "com.mintlab.minttalk.data.chat.api"
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:api-model:chat"))
            implementation(project(":foundation:util"))
        }
    }
}
