package com.mintlab.buildlogic.ios

import com.mintlab.buildlogic.jdkVersion
import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class IosAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("org.jetbrains.compose")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        pluginManager.apply("com.google.devtools.ksp")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            iosArm64(); iosSimulatorArm64()
            sourceSets.apply {
                val iosMain = maybeCreate("iosMain").apply { dependsOn(getByName("commonMain")) }
                getByName("iosArm64Main").dependsOn(iosMain)
                getByName("iosSimulatorArm64Main").dependsOn(iosMain)
                val iosTest = maybeCreate("iosTest").apply { dependsOn(getByName("commonTest")) }
                getByName("iosArm64Test").dependsOn(iosTest)
                getByName("iosSimulatorArm64Test").dependsOn(iosTest)
                getByName("iosMain").dependencies {
                    implementation(project(":core-inject:runtime"))
                }
            }
        }
        dependencies {
            add("kspIosArm64", libs.findLibrary("kotlin-inject-compiler").get())
            add("kspIosArm64", project(":core-inject:compiler"))
            add("kspIosSimulatorArm64", libs.findLibrary("kotlin-inject-compiler").get())
            add("kspIosSimulatorArm64", project(":core-inject:compiler"))
        }
    }
}
