plugins {
    `kotlin-dsl`
}

group = "com.mintlab.inject"
version = "1.0.0"

dependencies {
    compileOnly(libs.build.android.gradlePlugin)
    compileOnly(libs.build.kotlin.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("inject") {
            id = "mintlab.inject"
            implementationClass = "com.mintlab.inject.gradle.InjectLibraryPlugin"
        }
        register("injectApp") {
            id = "mintlab.inject.app"
            implementationClass = "com.mintlab.inject.gradle.InjectAppPlugin"
        }
    }
}
