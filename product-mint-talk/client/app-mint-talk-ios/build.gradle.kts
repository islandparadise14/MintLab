plugins {
    id("mintlab.ios.app")
}

kotlin {
    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "MintTalkShared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:build-config:impl"))
            implementation(project(":product-mint-talk:client:data-auth:impl"))
            implementation(project(":product-mint-talk:client:data-user:impl"))
            implementation(project(":product-mint-talk:client:data-chat:impl"))
            implementation(project(":base:client:network"))
            implementation(project(":base:client:database"))
            implementation(project(":product-mint-talk:client:navigation:impl"))
            implementation(project(":product-mint-talk:client:feature-home:impl"))
            implementation(project(":product-mint-talk:client:feature-chat-detail:impl"))
            implementation(project(":product-mint-talk:client:ui"))
            implementation(libs.material3)
        }
    }
}
