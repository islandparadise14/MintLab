plugins {
    id("mintlab.android.app")
}

android {
    namespace = "com.mintlab.minttalk.demo.home"
    defaultConfig {
        applicationId = "com.mintlab.minttalk.demo.home"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(":product-mint-talk:client:build-config:impl"))
    implementation(project(":product-mint-talk:client:data-auth:impl"))
    implementation(project(":product-mint-talk:client:data-user:impl"))
    implementation(project(":base:client:network"))
    implementation(project(":base:client:database"))
    implementation(project(":product-mint-talk:client:navigation:impl"))
    implementation(project(":product-mint-talk:client:feature-home:impl"))
    implementation(project(":product-mint-talk:client:ui"))
}
