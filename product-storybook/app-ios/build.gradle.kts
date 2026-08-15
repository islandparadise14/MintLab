plugins {
    id("mintlab.ios.app")
}

kotlin {
    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "StorybookShared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":product-storybook:ui"))
            implementation(project(":product-storybook:navigation:impl"))
            implementation(project(":product-storybook:feature-home:impl"))
            implementation(project(":product-storybook:feature-detail:impl"))
            implementation(libs.material3)
        }
    }
}
