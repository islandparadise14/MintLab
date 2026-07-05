plugins {
    id("mintlab.base")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

kotlin {
    android { namespace = "com.mintlab.coreinject" }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlin.inject.runtime)
            implementation(libs.jb.lifecycle.viewmodel.compose)
        }
    }
}

dependencies {
    add("kspAndroid", libs.kotlin.inject.compiler)
    add("kspIosArm64", libs.kotlin.inject.compiler)
    add("kspIosSimulatorArm64", libs.kotlin.inject.compiler)
    add("kspJvm", libs.kotlin.inject.compiler)
    add("kspWasmJs", libs.kotlin.inject.compiler)
}
