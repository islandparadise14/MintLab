plugins {
    id("mintlab.web.app")
}

kotlin {
    sourceSets {
        val wasmJsMain by getting {
            dependencies {
                implementation(project(":product-storybook:ui"))
                implementation(project(":product-storybook:feature-home:impl"))
            }
        }
    }
}
