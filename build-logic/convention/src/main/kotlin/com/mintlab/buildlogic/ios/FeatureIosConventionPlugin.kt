package com.mintlab.buildlogic.ios

import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class FeatureIosConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        configure<KotlinMultiplatformExtension> {
            iosArm64(); iosSimulatorArm64()
            sourceSets.apply {
                val iosMain = maybeCreate("iosMain").apply { dependsOn(getByName("commonMain")) }
                getByName("iosArm64Main").dependsOn(iosMain)
                getByName("iosSimulatorArm64Main").dependsOn(iosMain)
                val iosTest = maybeCreate("iosTest").apply { dependsOn(getByName("commonTest")) }
                getByName("iosArm64Test").dependsOn(iosTest)
                getByName("iosSimulatorArm64Test").dependsOn(iosTest)
            }
        }
        dependencies {
            add("kspIosArm64", libs.findLibrary("kotlin-inject-compiler").get())
            add("kspIosSimulatorArm64", libs.findLibrary("kotlin-inject-compiler").get())
        }
    }
}
