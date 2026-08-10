plugins {
    `kotlin-dsl`
}

group = "com.mintlab.buildlogic"

val jvmVersion = libs.versions.jvmToolchain.get().toInt()

java {
    sourceCompatibility = JavaVersion.toVersion(jvmVersion)
    targetCompatibility = JavaVersion.toVersion(jvmVersion)
}

dependencies {
    compileOnly(libs.build.android.gradlePlugin)
    compileOnly(libs.build.kotlin.gradlePlugin)
    compileOnly(libs.build.kotlin.compose.gradlePlugin)
    compileOnly(libs.build.compose.multiplatform.gradlePlugin)
    compileOnly(libs.build.ksp.gradlePlugin)
    implementation(libs.inject.gradle.plugin)
}

gradlePlugin {
    plugins {
        // ── Base KMP ──────────────────────────────────────────────────────────
        register("base") {
            id = "mintlab.base"
            implementationClass = "com.mintlab.buildlogic.BaseConventionPlugin"
        }
        // ── API ───────────────────────────────────────────────────────────────
        register("api") {
            id = "mintlab.api"
            implementationClass = "com.mintlab.buildlogic.ApiConventionPlugin"
        }
        // ── Data (composable) ─────────────────────────────────────────────────
        register("data") {
            id = "mintlab.data"
            implementationClass = "com.mintlab.buildlogic.DataConventionPlugin"
        }
        register("androidData") {
            id = "mintlab.data.android"
            implementationClass = "com.mintlab.buildlogic.android.DataAndroidConventionPlugin"
        }
        register("iosData") {
            id = "mintlab.data.ios"
            implementationClass = "com.mintlab.buildlogic.ios.DataIosConventionPlugin"
        }
        register("desktopData") {
            id = "mintlab.data.desktop"
            implementationClass = "com.mintlab.buildlogic.desktop.DataDesktopConventionPlugin"
        }
        register("webData") {
            id = "mintlab.data.web"
            implementationClass = "com.mintlab.buildlogic.web.DataWebConventionPlugin"
        }
        // ── Feature (composable) ──────────────────────────────────────────────
        register("feature") {
            id = "mintlab.feature"
            implementationClass = "com.mintlab.buildlogic.FeatureConventionPlugin"
        }
        register("androidFeature") {
            id = "mintlab.feature.android"
            implementationClass = "com.mintlab.buildlogic.android.FeatureAndroidConventionPlugin"
        }
        register("iosFeature") {
            id = "mintlab.feature.ios"
            implementationClass = "com.mintlab.buildlogic.ios.FeatureIosConventionPlugin"
        }
        register("desktopFeature") {
            id = "mintlab.feature.desktop"
            implementationClass = "com.mintlab.buildlogic.desktop.FeatureDesktopConventionPlugin"
        }
        register("webFeature") {
            id = "mintlab.feature.web"
            implementationClass = "com.mintlab.buildlogic.web.FeatureWebConventionPlugin"
        }
        // ── Android ───────────────────────────────────────────────────────────
        register("androidApp") {
            id = "mintlab.android.app"
            implementationClass = "com.mintlab.buildlogic.android.AndroidAppConventionPlugin"
        }
        // ── Desktop ───────────────────────────────────────────────────────────
        register("desktopApp") {
            id = "mintlab.desktop.app"
            implementationClass = "com.mintlab.buildlogic.desktop.DesktopAppConventionPlugin"
        }
        // ── iOS ───────────────────────────────────────────────────────────────
        register("iosApp") {
            id = "mintlab.ios.app"
            implementationClass = "com.mintlab.buildlogic.ios.IosAppConventionPlugin"
        }
        // ── Web ───────────────────────────────────────────────────────────────
        register("webApp") {
            id = "mintlab.web.app"
            implementationClass = "com.mintlab.buildlogic.web.WebAppConventionPlugin"
        }
        // ── Server ───────────────────────────────────────────────────────────
        register("serverApi") {
            id = "mintlab.server.api"
            implementationClass = "com.mintlab.buildlogic.server.ServerApiConventionPlugin"
        }
        register("serverApplication") {
            id = "mintlab.server.application"
            implementationClass = "com.mintlab.buildlogic.server.ServerApplicationConventionPlugin"
        }
        register("serverController") {
            id = "mintlab.server.controller"
            implementationClass = "com.mintlab.buildlogic.server.ServerControllerConventionPlugin"
        }
        register("serverService") {
            id = "mintlab.server.service"
            implementationClass = "com.mintlab.buildlogic.server.ServerServiceConventionPlugin"
        }
        register("serverInfrastructure") {
            id = "mintlab.server.infrastructure"
            implementationClass = "com.mintlab.buildlogic.server.ServerInfrastructureConventionPlugin"
        }
    }
}
