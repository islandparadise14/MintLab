package com.mintlab.buildlogic.android

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryExtension
import com.google.devtools.ksp.gradle.KspExtension
import com.mintlab.buildlogic.compileSdk
import com.mintlab.buildlogic.libs
import com.mintlab.buildlogic.minSdk
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class FeatureAndroidConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val cSdk = compileSdk; val mSdk = minSdk
        pluginManager.apply("com.android.kotlin.multiplatform.library")

        val resourcesDir = layout.buildDirectory.dir("generated/core-inject-resources")
        configure<KspExtension> {
            arg("core.inject.resources.dir", resourcesDir.get().asFile.absolutePath)
        }
        configure<KotlinMultiplatformExtension> {
            extensions.configure<KotlinMultiplatformAndroidLibraryExtension> {
                compileSdk = cSdk
                minSdk = mSdk
                withHostTestBuilder {}.configure {}
            }
            sourceSets.getByName("androidMain").resources.srcDir(resourcesDir)
        }
    }
}
