package com.mintlab.inject.gradle

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.attributes.Attribute
import org.gradle.api.attributes.Category
import org.gradle.api.attributes.Usage
import org.gradle.api.file.FileCollection
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.register
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinPlatformType

/**
 * 앱(DI 집계 루트) 모듈용(mintlab.inject.app).
 * 의존 모듈의 마커를 스캔해 AppComponent를 생성하고 kotlin-inject compiler를 배선한다.
 * 플랫폼 플러그인(Android/JVM/KMP)에 따라 알맞은 배선을 선택한다.
 */
class InjectAppPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("mintlab.inject")

        // ── Android 앱: variant별 마커 집계 ───────────────────────────────────
        pluginManager.withPlugin("com.android.application") {
            configure<ApplicationExtension> {
                buildTypes.all {
                    val btName = name
                    sourceSets.getByName(btName).java.srcDir(
                        target.layout.buildDirectory.dir("generated/mintlab-inject/$btName/kotlin").get().asFile
                    )
                }
            }

            configure<ApplicationAndroidComponentsExtension> {
                onVariants { variant ->
                    val variantName = variant.name
                    val generateTask = tasks.register<GenerateAppComponentTask>(
                        "generate${variantName.replaceFirstChar { it.uppercaseChar() }}AppComponent"
                    ) {
                        runtimeClasspath.from(
                            configurations.named("${variantName}RuntimeClasspath").map { conf ->
                                conf.incoming.artifactView {
                                    attributes {
                                        attribute(
                                            Attribute.of("artifactType", String::class.java),
                                            "android-classes-jar",
                                        )
                                    }
                                    isLenient = true
                                }.files
                            }
                        )
                        outputDir.set(
                            target.layout.buildDirectory.dir("generated/mintlab-inject/$variantName/kotlin")
                        )
                    }
                    variant.sources.kotlin?.addGeneratedSourceDirectory(
                        generateTask,
                        GenerateAppComponentTask::outputDir,
                    )
                    val kspTaskName = "ksp${variantName.replaceFirstChar { it.uppercaseChar() }}Kotlin"
                    tasks.configureEach {
                        if (name == kspTaskName) dependsOn(generateTask)
                    }
                }
            }

            dependencies.add("implementation", project(":library-mintlab-inject:runtime"))
            dependencies.add("ksp", kotlinInjectCompiler())
        }

        // ── JVM 서버 앱: runtimeClasspath 마커 집계 ───────────────────────────
        pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
            val generateTask = tasks.register<GenerateServerAppComponentTask>("generateAppComponent") {
                runtimeClasspath.from(configurations.named("runtimeClasspath"))
                outputDir.set(layout.buildDirectory.dir("generated/mintlab-inject/kotlin"))
            }
            configure<KotlinJvmProjectExtension> {
                sourceSets.getByName("main").kotlin.srcDir(generateTask.map { it.outputDir })
            }
            dependencies.add("ksp", kotlinInjectCompiler())
        }

        // ── KMP 앱(desktop/web/ios): 타깃별 마커 집계 ─────────────────────────
        // KSP가 소스 디렉토리를 배선하기 전에 등록되어야 하므로 타깃 생성 시점(configureEach)에 lazy 배선한다.
        pluginManager.withPlugin("org.jetbrains.kotlin.multiplatform") {
            val kmp = extensions.getByType<KotlinMultiplatformExtension>()
            // 타깃별 kspXxx config는 Native 타깃에서 생성 소스가 컴파일에 등록되지 않으므로 글로벌 ksp 사용
            dependencies.add("ksp", kotlinInjectCompiler())
            var iosWired = false
            kmp.targets.configureEach {
                when {
                    name == "jvm" -> wireKmpAppTarget(
                        kmp, taskName = "generateJvmAppComponent", sourceSetName = "jvmMain", outputSubDir = "jvm",
                        markerJars = configurations.named("jvmRuntimeClasspath").map { it },
                    )
                    name == "wasmJs" -> wireKmpAppTarget(
                        kmp, taskName = "generateWasmJsAppComponent", sourceSetName = "wasmJsMain", outputSubDir = "wasmJs",
                        markerJars = jvmVariantMarkerJars(
                            "wasmJs",
                            listOf("commonMainApi", "commonMainImplementation", "wasmJsMainApi", "wasmJsMainImplementation"),
                        ),
                    )
                    name.startsWith("ios") && !iosWired -> {
                        iosWired = true
                        wireKmpAppTarget(
                            kmp, taskName = "generateIosAppComponent", sourceSetName = "iosMain", outputSubDir = "ios",
                            markerJars = jvmVariantMarkerJars(
                                "ios",
                                listOf("commonMainApi", "commonMainImplementation", "iosMainApi", "iosMainImplementation"),
                            ),
                            kmpCreate = true,
                        )
                    }
                }
            }
        }
    }

    private fun Project.wireKmpAppTarget(
        kmp: KotlinMultiplatformExtension,
        taskName: String,
        sourceSetName: String,
        outputSubDir: String,
        markerJars: Any,
        kmpCreate: Boolean = false,
    ) {
        val generateTask = tasks.register<GenerateAppComponentTask>(taskName) {
            runtimeClasspath.from(markerJars)
            outputDir.set(layout.buildDirectory.dir("generated/mintlab-inject/$outputSubDir/kotlin"))
            this.kmpCreate.set(kmpCreate)
        }
        kmp.sourceSets.matching { it.name == sourceSetName }.configureEach {
            kotlin.srcDir(generateTask.map { it.outputDir })
        }
    }

    /**
     * klib 타깃(wasm/ios)의 klib에는 .class 마커가 없으므로,
     * 같은 의존성 그래프를 jvm variant로 다시 해석해 마커가 담긴 jar들을 얻는다.
     * jvm 타깃이 없는 의존 모듈은 lenient 하게 건너뛴다(해당 모듈의 바인딩은 누락됨).
     */
    private fun Project.jvmVariantMarkerJars(targetName: String, parentConfigNames: List<String>): FileCollection {
        val markerConfig = configurations.create(
            "mintlabInject${targetName.replaceFirstChar { it.uppercaseChar() }}Markers"
        ) {
            isCanBeConsumed = false
            isCanBeResolved = true
            attributes {
                attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage::class.java, Usage.JAVA_RUNTIME))
                attribute(Category.CATEGORY_ATTRIBUTE, objects.named(Category::class.java, Category.LIBRARY))
                attribute(KotlinPlatformType.attribute, KotlinPlatformType.jvm)
            }
        }
        configurations.configureEach {
            if (name in parentConfigNames) markerConfig.extendsFrom(this)
        }
        return markerConfig.incoming.artifactView { isLenient = true }.files
    }

    private fun Project.kotlinInjectCompiler() =
        extensions.getByType<VersionCatalogsExtension>().named("libs")
            .findLibrary("kotlin-inject-compiler").get()
}
