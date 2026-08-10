package com.mintlab.inject.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction

abstract class GenerateServerAppComponentTask : DefaultTask() {

    @get:InputFiles
    @get:Classpath
    abstract val runtimeClasspath: ConfigurableFileCollection

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val scan = scanMarkers(runtimeClasspath.files)
        val modules = scan.modules
        val provides = scan.provides
        val sets = scan.sets
        val maps = scan.maps

        val outputFile = outputDir.get().asFile
            .resolve("com/mintlab/coreinject/generated/AppComponent.kt")
        outputFile.parentFile.mkdirs()

        val allImports = buildList {
            modules.sorted().forEach { add("import $it") }
            provides.sorted().forEach { add("import $it") }
            sets.sorted().forEach { add("import $it") }
            maps.sortedBy { it.first }.forEach { (valueFqn, keyFqn) ->
                add("import $valueFqn")
                if (!keyFqn.matches(Regex("^kotlin\\.[A-Z][^.]+$"))) add("import $keyFqn")
            }
            add("import com.mintlab.coreinject.Singleton")
            add("import me.tatarka.inject.annotations.Component")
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
}
""".trimIndent()
        )
    }
}
