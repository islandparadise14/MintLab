plugins {
    id("mintlab.api")
}

kotlin {
    android {
        namespace = "com.mintlab.minttalk.data.user.api"
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:api-model:user"))
            implementation(project(":foundation:util"))
        }
    }
}
