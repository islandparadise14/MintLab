package com.mintlab.buildlogic.server

import com.google.devtools.ksp.gradle.KspExtension
import com.mintlab.buildlogic.jdkVersion
import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class ServerControllerConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.jvm")
        pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
        pluginManager.apply("com.google.devtools.ksp")
        configure<KotlinJvmProjectExtension> { jvmToolchain(jdk) }

        val resourcesDir = layout.buildDirectory.dir("generated/core-inject-resources").get().asFile
        configure<KspExtension> {
            arg("core.inject.resources.dir", resourcesDir.absolutePath)
        }
        configure<KotlinJvmProjectExtension> {
            sourceSets.getByName("main").resources.srcDir(resourcesDir)
        }

        dependencies {
            "implementation"(libs.findLibrary("kotlinx-coroutines-core").get())
            "implementation"(libs.findLibrary("kotlinx-serialization-json").get())
            "implementation"(project(":core-inject:runtime"))
            "ksp"(project(":core-inject:compiler"))
        }
    }
}
