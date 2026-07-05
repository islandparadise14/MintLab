package com.mintlab.buildlogic

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class BaseConventionPlugin : Plugin<Project> {
    @OptIn(ExperimentalWasmDsl::class)
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion; val cSdk = compileSdk; val mSdk = minSdk
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("com.android.kotlin.multiplatform.library")
        configure<KotlinMultiplatformExtension> {
            jvmToolchain(jdk)
            jvm()
            iosArm64(); iosSimulatorArm64()
            wasmJs { browser() }
            sourceSets.apply {
                val iosMain = maybeCreate("iosMain").apply { dependsOn(getByName("commonMain")) }
                getByName("iosArm64Main").dependsOn(iosMain)
                getByName("iosSimulatorArm64Main").dependsOn(iosMain)
                val iosTest = maybeCreate("iosTest").apply { dependsOn(getByName("commonTest")) }
                getByName("iosArm64Test").dependsOn(iosTest)
                getByName("iosSimulatorArm64Test").dependsOn(iosTest)
                getByName("jvmTest").dependsOn(getByName("commonTest"))
                getByName("wasmJsTest").dependsOn(getByName("commonTest"))
            }
            extensions.configure<KotlinMultiplatformAndroidLibraryExtension> {
                compileSdk = cSdk
                minSdk = mSdk
                withHostTestBuilder {}.configure {}
            }
        }
    }
}
