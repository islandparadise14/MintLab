package com.mintlab.coreinject.gradle

import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.register
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

class CoreInjectAppPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.withPlugin("com.android.application") {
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
        }

        pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
            val generateTask = tasks.register<GenerateServerAppComponentTask>("generateAppComponent") {
                runtimeClasspath.from(configurations.named("runtimeClasspath"))
                outputDir.set(layout.buildDirectory.dir("generated/core-inject/kotlin"))
            }
            configure<KotlinJvmProjectExtension> {
                sourceSets.getByName("main").kotlin.srcDir(generateTask.map { it.outputDir })
            }
        }
    }
}
