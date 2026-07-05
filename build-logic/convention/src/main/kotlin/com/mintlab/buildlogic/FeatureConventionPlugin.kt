package com.mintlab.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class FeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("org.jetbrains.compose")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        pluginManager.apply("com.google.devtools.ksp")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            sourceSets.commonMain.dependencies {
                implementation(libs.findLibrary("kotlin-inject-runtime").get())
                implementation(project(":base:client:ui"))
                implementation(project(":core-design-system"))
                implementation(project(":foundation:resource"))
                implementation(project(":foundation:util"))
                implementation(libs.findLibrary("material3").get())
                implementation(libs.findLibrary("jb-lifecycle-viewmodel-compose").get())
                implementation(libs.findLibrary("jb-lifecycle-runtime-compose").get())
            }
        }
        dependencies {
            add("kspCommonMainMetadata", libs.findLibrary("kotlin-inject-compiler").get())
        }
    }
}
