plugins {
    id("mintlab.base")
}

kotlin {
    android { namespace = "com.mintlab.coreinject.annotations" }
    sourceSets {
        commonMain.dependencies {
            api(libs.kotlin.inject.runtime)
        }
    }
}
