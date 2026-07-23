package com.mintlab.buildlogic.web

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class FeatureWebConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalWasmDsl::class)
    override fun apply(target: Project) = with(target) {
        configure<KotlinMultiplatformExtension> {
            wasmJs { browser() }
            sourceSets.getByName("wasmJsTest").dependsOn(sourceSets.getByName("commonTest"))
        }
    }
}
