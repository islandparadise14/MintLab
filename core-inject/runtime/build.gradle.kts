plugins {
    id("mintlab.base")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    android { namespace = "com.mintlab.coreinject" }
    sourceSets {
        commonMain.dependencies {
            api(project(":core-inject:annotations"))
            implementation(libs.jb.lifecycle.viewmodel.compose)
        }
    }
}
