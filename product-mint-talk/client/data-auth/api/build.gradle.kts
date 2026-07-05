plugins {
    id("mintlab.api")
}

kotlin {
    android {
        namespace = "com.mintlab.minttalk.data.auth.api"
    }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:api-model:auth"))
            implementation(project(":foundation:util"))
        }
    }
}
