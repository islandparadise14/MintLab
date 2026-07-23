package com.mintlab.buildlogic.server

import com.mintlab.buildlogic.GenerateServerAppComponentTask
import com.mintlab.buildlogic.jdkVersion
import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.register
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class ServerApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.jvm")
        pluginManager.apply("io.ktor.plugin")
        pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
        pluginManager.apply("com.google.devtools.ksp")
        configure<KotlinJvmProjectExtension> { jvmToolchain(jdk) }

        val generateTask = tasks.register<GenerateServerAppComponentTask>("generateAppComponent") {
            runtimeClasspath.from(configurations.named("runtimeClasspath"))
            outputDir.set(layout.buildDirectory.dir("generated/core-inject/kotlin"))
        }

        configure<KotlinJvmProjectExtension> {
            sourceSets.getByName("main").kotlin.srcDir(generateTask.map { it.outputDir })
        }

        dependencies {
            "implementation"(libs.findLibrary("kotlinx-coroutines-core").get())
            "implementation"(libs.findLibrary("kotlinx-serialization-json").get())
            "implementation"(libs.findLibrary("kotlin-inject-runtime").get())
            "ksp"(libs.findLibrary("kotlin-inject-compiler").get())
        }
    }
}
