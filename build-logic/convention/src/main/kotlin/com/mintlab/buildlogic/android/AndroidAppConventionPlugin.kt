package com.mintlab.buildlogic.android

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import com.mintlab.buildlogic.GenerateAppComponentTask
import com.mintlab.buildlogic.compileSdk
import com.mintlab.buildlogic.configureKotlinJvmTarget
import com.mintlab.buildlogic.javaVersion
import com.mintlab.buildlogic.libs
import com.mintlab.buildlogic.minSdk
import com.mintlab.buildlogic.targetSdk
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.register

class AndroidAppConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        val cSdk = compileSdk; val mSdk = minSdk; val tSdk = targetSdk; val javaVer = javaVersion
        pluginManager.apply("com.android.application")
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        pluginManager.apply("com.google.devtools.ksp")
        configure<ApplicationExtension> {
            compileSdk = cSdk
            defaultConfig {
                minSdk = mSdk
                targetSdk = tSdk
                testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }
            buildTypes {
                release {
                    isMinifyEnabled = true
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                }
            }
            compileOptions {
                sourceCompatibility = javaVer
                targetCompatibility = javaVer
            }
            buildFeatures { compose = true }
        }
        configureKotlinJvmTarget()

        configure<ApplicationAndroidComponentsExtension> {
            onVariants { variant ->
                val generateTask = tasks.register<GenerateAppComponentTask>(
                    "generate${variant.name.replaceFirstChar { it.uppercaseChar() }}AppComponent"
                ) {
                    runtimeClasspath.from(
                        configurations.named("${variant.name}RuntimeClasspath")
                    )
                    outputDir.set(
                        layout.buildDirectory.dir("generated/core-inject/${variant.name}/kotlin")
                    )
                }
                variant.sources.kotlin?.addGeneratedSourceDirectory(
                    generateTask,
                    GenerateAppComponentTask::outputDir,
                )
            }
        }

        dependencies {
            "implementation"(project(":core-inject:runtime"))
            "ksp"(libs.findLibrary("kotlin-inject-compiler").get())
            "implementation"(libs.findLibrary("androidx-core-ktx").get())
            "implementation"(libs.findLibrary("androidx-activity-compose").get())
            "implementation"(platform(libs.findLibrary("androidx-compose-bom").get()))
            "implementation"(libs.findLibrary("androidx-compose-material3").get())
            "implementation"(libs.findLibrary("androidx-compose-ui").get())
            "implementation"(libs.findLibrary("androidx-lifecycle-runtime-ktx").get())
        }
    }
}
