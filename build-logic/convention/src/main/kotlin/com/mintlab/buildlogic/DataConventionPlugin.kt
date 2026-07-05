package com.mintlab.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class DataConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("com.google.devtools.ksp")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            sourceSets.commonMain.dependencies {
                implementation(libs.findLibrary("kotlin-inject-runtime").get())
                implementation(project(":base:client:network"))
                implementation(project(":foundation:util"))
            }
        }
        dependencies {
            add("kspCommonMainMetadata", libs.findLibrary("kotlin-inject-compiler").get())
        }
    }
}
