package com.mintlab.buildlogic

import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal val Project.compileSdk: Int
    get() = libs.findVersion("compileSdk").get().requiredVersion.toInt()

internal val Project.minSdk: Int
    get() = libs.findVersion("minSdk").get().requiredVersion.toInt()

internal val Project.targetSdk: Int
    get() = libs.findVersion("targetSdk").get().requiredVersion.toInt()

internal val Project.jdkVersion: Int
    get() = libs.findVersion("jvmToolchain").get().requiredVersion.toInt()

internal val Project.javaVersion: JavaVersion
    get() = JavaVersion.toVersion(jdkVersion)

internal fun Project.configureKotlinJvmTarget() {
    val jdk = jdkVersion
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions { jvmTarget.set(JvmTarget.fromTarget(jdk.toString())) }
    }
}
