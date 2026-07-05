plugins {
    id("mintlab.base")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    android { namespace = "com.mintlab.coredesignsystem" }
    sourceSets {
        commonMain.dependencies {
            implementation(project(":foundation:resource"))
            implementation(libs.material3)
            implementation(libs.compose.components.resources)
        }
    }
}
