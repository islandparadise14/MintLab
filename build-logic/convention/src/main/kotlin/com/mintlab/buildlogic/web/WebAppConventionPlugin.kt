package com.mintlab.buildlogic.web

import com.mintlab.buildlogic.jdkVersion
import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class WebAppConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalWasmDsl::class)
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("org.jetbrains.compose")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        pluginManager.apply("mintlab.inject.app")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            wasmJs {
                browser()
                binaries.executable()
            }
            sourceSets.apply {
                getByName("wasmJsTest").dependsOn(getByName("commonTest"))
                getByName("wasmJsMain").dependencies {
                    implementation(libs.findLibrary("compose-runtime").get())
                    implementation(libs.findLibrary("compose-foundation").get())
                    implementation(libs.findLibrary("compose-ui").get())
                }
            }
        }
    }
}
