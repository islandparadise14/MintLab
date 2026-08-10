package com.mintlab.buildlogic.ios

import com.mintlab.buildlogic.jdkVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class IosAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val jdk = jdkVersion
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("org.jetbrains.compose")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        // KSP가 타깃별 소스 배선을 끝내기 전에 inject가 적용되어야 하므로 타깃 선언보다 먼저 둔다
        pluginManager.apply("mintlab.inject.app")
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
            }
        }
    }
}
