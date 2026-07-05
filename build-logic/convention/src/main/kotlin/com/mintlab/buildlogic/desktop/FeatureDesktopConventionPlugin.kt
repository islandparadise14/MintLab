package com.mintlab.buildlogic.desktop

import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class FeatureDesktopConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        configure<KotlinMultiplatformExtension> {
            jvm()
            sourceSets.getByName("jvmTest").dependsOn(sourceSets.getByName("commonTest"))
        }
        dependencies {
            add("kspJvm", libs.findLibrary("kotlin-inject-compiler").get())
        }
    }
}
