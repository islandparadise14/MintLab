plugins {
    id("mintlab.feature")
    id("mintlab.feature.android")
    id("mintlab.feature.ios")
}

kotlin {
    android { namespace = "com.mintlab.minttalk.feature.chatdetail" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:feature-chat-detail:api"))
            implementation(project(":product-mint-talk:client:data-chat:api"))
            implementation(project(":product-mint-talk:client:data-user:api"))
            implementation(project(":product-mint-talk:client:navigation:api"))
            implementation(project(":product-mint-talk:client:initializer:api"))
        }
    }
}
