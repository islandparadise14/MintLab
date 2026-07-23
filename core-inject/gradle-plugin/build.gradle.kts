plugins {
    `kotlin-dsl`
}

group = "com.mintlab.coreinject"
version = "1.0.0"

dependencies {
    compileOnly(libs.build.android.gradlePlugin)
    compileOnly(libs.build.kotlin.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("coreInjectApp") {
            id = "com.mintlab.core-inject.app"
            implementationClass = "com.mintlab.coreinject.gradle.CoreInjectAppPlugin"
        }
    }
}
