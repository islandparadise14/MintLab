plugins {
    id("mintlab.android.app")
}

android {
    namespace = "com.mintlab.storybook"
    defaultConfig {
        applicationId = "com.mintlab.storybook"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(":product-storybook:ui"))
    implementation(project(":product-storybook:navigation:impl"))
    implementation(project(":product-storybook:feature-home:impl"))
    implementation(project(":product-storybook:feature-detail:impl"))
}
