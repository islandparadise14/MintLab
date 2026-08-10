plugins {
    id("mintlab.base")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    android { namespace = "com.mintlab.coreinject" }
    sourceSets {
        commonMain.dependencies {
            api(project(":library-mintlab-inject:annotations"))
            api(libs.kotlin.inject.runtime)
            api(libs.jb.lifecycle.viewmodel.compose)
        }
    }
}
