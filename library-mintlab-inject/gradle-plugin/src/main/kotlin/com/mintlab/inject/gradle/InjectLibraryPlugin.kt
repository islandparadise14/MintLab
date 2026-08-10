package com.mintlab.inject.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * 라이브러리 모듈용(mintlab.inject).
 * runtime 의존성과 marker compiler(KSP)를 모듈 타입(KMP/JVM)에 맞게 배선한다.
 */
class InjectLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.google.devtools.ksp")

        pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
            configure<KotlinMultiplatformExtension> {
                sourceSets.commonMain.dependencies {
                    implementation(project(":library-mintlab-inject:runtime"))
                }
            }
            // kspCommonMainMetadata는 KSP 2.x에서 태스크가 생성되지 않으므로 ksp 글로벌 config 사용
            dependencies.add("ksp", project(":library-mintlab-inject:compiler"))
        }

        pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
            dependencies.add("implementation", project(":library-mintlab-inject:runtime"))
            dependencies.add("ksp", project(":library-mintlab-inject:compiler"))
        }
    }
}
