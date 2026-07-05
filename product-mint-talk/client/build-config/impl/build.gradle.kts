plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
}

kotlin {
    jvmToolchain(libs.versions.jvmToolchain.get().toInt())
    iosArm64()
    iosSimulatorArm64()
    android {
        namespace = "com.mintlab.minttalk.buildconfig"
        compileSdk = libs.versions.compileSdk.get().toInt()
        minSdk = libs.versions.minSdk.get().toInt()
        withHostTestBuilder {}.configure {}
    }
    sourceSets {
        val iosMain by creating { dependsOn(commonMain.get()) }
        getByName("iosArm64Main").dependsOn(iosMain)
        getByName("iosSimulatorArm64Main").dependsOn(iosMain)
        commonMain.dependencies {
            implementation(project(":product-mint-talk:client:build-config:api"))
        }
    }
}
