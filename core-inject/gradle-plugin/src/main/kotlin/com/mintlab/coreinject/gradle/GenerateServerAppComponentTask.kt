package com.mintlab.coreinject.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import java.util.zip.ZipFile

abstract class GenerateServerAppComponentTask : DefaultTask() {

    @get:InputFiles
    @get:Classpath
    abstract val runtimeClasspath: ConfigurableFileCollection

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val modules = mutableSetOf<String>()
        val provides = mutableSetOf<String>()
        val sets = mutableSetOf<String>()
        val maps = mutableSetOf<Pair<String, String>>() // valueFqn to keyFqn

        runtimeClasspath.files.forEach { file ->
            if (!file.exists() || !file.isFile) return@forEach
            try {
                ZipFile(file).use { zip ->
                    zip.entries().asSequence().forEach { entry ->
                        if (entry.isDirectory) return@forEach
                        val name = entry.name
                        when {
                            name.startsWith("META-INF/core-inject/mod/") ->
                                modules.add(name.removePrefix("META-INF/core-inject/mod/").replace("/", "."))
                            name.startsWith("META-INF/core-inject/provide/") ->
                                provides.add(name.removePrefix("META-INF/core-inject/provide/").replace("/", "."))
                            name.startsWith("META-INF/core-inject/set/") ->
                                sets.add(name.removePrefix("META-INF/core-inject/set/").replace("/", "."))
                            name.startsWith("META-INF/core-inject/map/") -> {
                                val valueFqn = name.removePrefix("META-INF/core-inject/map/").replace("/", ".")
                                val keyFqn = zip.getInputStream(entry).bufferedReader().readText().trim()
                                if (keyFqn.isNotEmpty()) maps.add(valueFqn to keyFqn)
                            }
                        }
                    }
                }
            } catch (_: Exception) {}
        }

        val outputFile = outputDir.get().asFile
            .resolve("com/mintlab/coreinject/generated/AppComponent.kt")
        outputFile.parentFile.mkdirs()

        if (modules.isEmpty() && provides.isEmpty() && sets.isEmpty() && maps.isEmpty()) {
            outputFile.writeText("package com.mintlab.coreinject.generated\n")
            return
        }

        val allImports = buildList {
            modules.sorted().forEach { add("import $it") }
            provides.sorted().forEach { add("import $it") }
            sets.sorted().forEach { add("import $it") }
            maps.sortedBy { it.first }.forEach { (valueFqn, keyFqn) ->
                add("import $valueFqn")
                if (!keyFqn.matches(Regex("^kotlin\\.[A-Z][^.]+$"))) add("import $keyFqn")
            }
            add("import me.tatarka.inject.annotations.Component")
            add("import me.tatarka.inject.annotations.Singleton")
        }.distinct().sorted().joinToString("\n")

        val superTypesStr = modules.map { it.substringAfterLast(".") }.joinToString(", ")
        val supertypeClause = if (superTypesStr.isNotEmpty()) " : $superTypesStr" else ""

        val provideProps = provides.sorted().joinToString("\n") { fqn ->
            val s = fqn.substringAfterLast(".")
            "    abstract val ${s.replaceFirstChar { it.lowercaseChar() }}: $s"
        }
        val setProps = sets.sorted().joinToString("\n") { fqn ->
            val s = fqn.substringAfterLast(".")
            "    abstract val ${s.replaceFirstChar { it.lowercaseChar() }}s: Set<$s>"
        }
        val mapProps = maps.sortedBy { it.first }.joinToString("\n") { (valueFqn, keyFqn) ->
            val v = valueFqn.substringAfterLast(".")
            val k = keyFqn.substringAfterLast(".")
            "    abstract val ${v.replaceFirstChar { it.lowercaseChar() }}Map: Map<$k, $v>"
        }
        val allProps = listOf(provideProps, setProps, mapProps)
            .filter { it.isNotBlank() }
            .joinToString("\n\n")
        val propsSection = if (allProps.isNotBlank()) "\n\n$allProps" else ""

        outputFile.writeText(
            """
package com.mintlab.coreinject.generated

$allImports

@Singleton
@Component
abstract class AppComponent$supertypeClause {$propsSection

    companion object {
        fun create(): AppComponent = create<AppComponent>()
    }
}
""".trimIndent()
        )
    }
}
