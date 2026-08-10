package com.mintlab.buildlogic.server

import com.mintlab.buildlogic.jdkVersion
import com.mintlab.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class ServerApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.jvm")
        pluginManager.apply("io.ktor.plugin")
        pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
        pluginManager.apply("mintlab.inject.app")
        configure<KotlinJvmProjectExtension> { jvmToolchain(jdk) }

        dependencies {
            "implementation"(libs.findLibrary("kotlinx-coroutines-core").get())
            "implementation"(libs.findLibrary("kotlinx-serialization-json").get())
        }
    }
}
