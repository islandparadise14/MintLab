package com.mintlab.inject.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction

abstract class GenerateAppComponentTask : DefaultTask() {

    @get:InputFiles
    @get:Classpath
    abstract val runtimeClasspath: ConfigurableFileCollection

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    /**
     * 중간 fragment(예: iosMain)에서는 leaf fragment에 생성되는 create()를 참조할 수 없으므로,
     * @KmpComponentCreate expect 함수를 함께 생성해 kotlin-inject가 타깃별 actual을 만들게 한다.
     */
    @get:Input
    abstract val kmpCreate: Property<Boolean>

    init {
        kmpCreate.convention(false)
    }

    @TaskAction
    fun generate() {
        val scan = scanMarkers(runtimeClasspath.files)
        val vmModules = scan.vmModules
        val modules = scan.modules
        val provides = scan.provides
        val sets = scan.sets
        val maps = scan.maps

        val outputFile = outputDir.get().asFile
            .resolve("com/mintlab/coreinject/generated/AppComponent.kt")
        outputFile.parentFile.mkdirs()

        val allImports = buildList {
            if (vmModules.isEmpty()) {
                add("import com.mintlab.coreinject.ViewModelFactoryMap")
            } else {
                // kotlin-inject treats a typealias as a distinct type key, so the map property
                // must use the expanded type to match the @IntoMap binding key.
                add("import androidx.lifecycle.ViewModel")
                add("import com.mintlab.coreinject.ViewModelFactory")
                add("import kotlin.reflect.KClass")
            }
            vmModules.sorted().forEach { add("import $it") }
            modules.sorted().forEach { add("import $it") }
            provides.sorted().forEach { add("import $it") }
            sets.sorted().forEach { add("import $it") }
            maps.sortedBy { it.first }.forEach { (valueFqn, keyFqn) ->
                add("import $valueFqn")
                if (!keyFqn.matches(Regex("^kotlin\\.[A-Z][^.]+$"))) add("import $keyFqn")
            }
            add("import com.mintlab.coreinject.Singleton")
            add("import me.tatarka.inject.annotations.Component")
            if (kmpCreate.get()) add("import me.tatarka.inject.annotations.KmpComponentCreate")
        }.distinct().sorted().joinToString("\n")

        val vmSuperTypes = vmModules.joinToString(", ") { it.substringAfterLast(".") }
        val vmModuleDecl = if (vmSuperTypes.isEmpty()) {
            "interface ViewModelModule {\n    val viewModelFactories: ViewModelFactoryMap get() = emptyMap()\n}"
        } else {
            "interface ViewModelModule : $vmSuperTypes {\n    val viewModelFactories: Map<KClass<out ViewModel>, ViewModelFactory>\n}"
        }

        val modSuperTypes = modules.map { it.substringAfterLast(".") }
        val componentSuperTypes = (listOf("ViewModelModule") + modSuperTypes).joinToString(", ")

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

        val kmpCreateSection = if (kmpCreate.get()) {
            "\n\n@KmpComponentCreate\nexpect fun createAppComponent(): AppComponent"
        } else ""

        outputFile.writeText(
            """
package com.mintlab.coreinject.generated

$allImports

$vmModuleDecl

@Singleton
@Component
abstract class AppComponent : $componentSuperTypes {$propsSection
}$kmpCreateSection
""".trimIndent()
        )
    }
}
