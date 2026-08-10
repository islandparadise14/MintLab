package com.mintlab.buildlogic.desktop

import com.mintlab.buildlogic.jdkVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class DesktopAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("org.jetbrains.compose")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        pluginManager.apply("mintlab.inject.app")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            jvm()
            sourceSets.getByName("jvmTest").dependsOn(sourceSets.getByName("commonTest"))
        }
    }
}
