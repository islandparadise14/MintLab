package com.mintlab.coreinject.processor

import com.google.devtools.ksp.KspExperimental
import com.google.devtools.ksp.getDeclaredFunctions
import com.google.devtools.ksp.processing.CodeGenerator
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.processing.SymbolProcessorProvider
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSFile
import com.google.devtools.ksp.symbol.KSType
import com.google.devtools.ksp.symbol.Variance
import com.google.devtools.ksp.validate

private const val INJECT_VIEWMODEL = "com.mintlab.coreinject.InjectViewModel"
private const val INJECT_MODULE = "com.mintlab.coreinject.Module"
private const val INJECT_PROVIDES = "com.mintlab.coreinject.Provides"
private const val INJECT_INTO_SET = "com.mintlab.coreinject.IntoSet"
private const val INJECT_INTO_MAP = "com.mintlab.coreinject.IntoMap"
private const val KT_INJECT_PROVIDES = "me.tatarka.inject.annotations.Provides"
private const val KT_INJECT_INTO_SET = "me.tatarka.inject.annotations.IntoSet"
private const val KT_INJECT_INTO_MAP = "me.tatarka.inject.annotations.IntoMap"
private const val GENERATED_PACKAGE = "com.mintlab.coreinject.generated"

class InjectViewModelProcessorProvider : SymbolProcessorProvider {
    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor =
        InjectViewModelProcessor(
            codeGenerator = environment.codeGenerator,
            logger = environment.logger,
        )
}

class InjectViewModelProcessor(
    private val codeGenerator: CodeGenerator,
    private val logger: KSPLogger,
) : SymbolProcessor {

    private val processed = mutableSetOf<String>()

    @OptIn(KspExperimental::class)
    override fun process(resolver: Resolver): List<KSAnnotated> {
        val deferred = mutableListOf<KSAnnotated>()

        resolver.getSymbolsWithAnnotation(INJECT_VIEWMODEL).forEach { symbol ->
            if (!symbol.validate()) { deferred.add(symbol); return@forEach }
            if (symbol !is KSClassDeclaration) return@forEach

            val qualifiedName = symbol.qualifiedName?.asString() ?: return@forEach
            if (qualifiedName in processed) return@forEach

            val sourceFile = symbol.containingFile ?: run {
                logger.warn("[$INJECT_VIEWMODEL] $qualifiedName has no source file, skipping")
                return@forEach
            }

            val bindingsName = generateViewModelModule(symbol, sourceFile)
            writeMarker("vm", "$GENERATED_PACKAGE.$bindingsName")
            processed.add(qualifiedName)
        }

        resolver.getSymbolsWithAnnotation(INJECT_MODULE).forEach { symbol ->
            if (!symbol.validate()) { deferred.add(symbol); return@forEach }
            if (symbol !is KSClassDeclaration) return@forEach

            val qualifiedName = symbol.qualifiedName?.asString() ?: return@forEach
            if (qualifiedName in processed) return@forEach

            val sourceFile = symbol.containingFile ?: run {
                logger.warn("[$INJECT_MODULE] $qualifiedName has no source file, skipping")
                return@forEach
            }

            val bindingsName = generateModuleBindings(symbol, sourceFile)
            writeMarker("mod", "${symbol.packageName.asString()}.$bindingsName")
            processed.add(qualifiedName)
        }

        return deferred
    }

    private fun generateViewModelModule(classDecl: KSClassDeclaration, sourceFile: KSFile): String {
        val className = classDecl.simpleName.asString()
        val classPackage = classDecl.packageName.asString()
        val moduleName = "${className}ViewModelModule"

        val imports = mutableSetOf(
            "$classPackage.$className",
            "com.mintlab.coreinject.ViewModelFactory",
            "me.tatarka.inject.annotations.IntoMap",
            "me.tatarka.inject.annotations.Provides",
            "androidx.lifecycle.ViewModel",
            "kotlin.reflect.KClass",
        )

        data class Param(val name: String, val typeStr: String)
        val params = classDecl.primaryConstructor?.parameters.orEmpty().map { p ->
            Param(p.name!!.asString(), renderKSType(p.type.resolve(), imports))
        }

        val methodParams = if (params.isEmpty()) {
            ""
        } else {
            params.joinToString(",\n        ", prefix = "\n        ", postfix = ",\n    ") {
                "${it.name}: ${it.typeStr}"
            }
        }
        val constructorArgs = params.joinToString(", ") { it.name }
        val factory = if (params.isEmpty()) "{ $className() }" else "{ $className($constructorArgs) }"

        val importsStr = imports
            .filterNot { it.matches(Regex("^kotlin\\.[A-Z][^.]+$")) }
            .sorted()
            .joinToString("\n") { "import $it" }

        codeGenerator.createNewFile(
            dependencies = Dependencies(false, sourceFile),
            packageName = GENERATED_PACKAGE,
            fileName = moduleName,
        ).use { out ->
            out.write(
                """
package $GENERATED_PACKAGE

$importsStr

interface $moduleName {
    @Provides @IntoMap
    fun provide$className($methodParams): Pair<KClass<out ViewModel>, ViewModelFactory> =
        $className::class to $factory
}
""".trimIndent().toByteArray()
            )
        }

        return moduleName
    }

    private fun generateModuleBindings(classDecl: KSClassDeclaration, sourceFile: KSFile): String {
        val className = classDecl.simpleName.asString()
        val classPackage = classDecl.packageName.asString()
        val bindingsName = "${className}Bindings"

        val imports = mutableSetOf("$classPackage.$className")

        data class FnInfo(
            val name: String,
            val params: List<Pair<String, String>>,
            val returnType: String,
            val ktAnnotations: List<String>,
            val isAbstract: Boolean,
            val ourAnnotFqns: Set<String>,
            val returnFqn: String?,
            val mapKeyFqn: String? = null,
            val mapValueFqn: String? = null,
        )

        val ourAnnotations = setOf(INJECT_PROVIDES, INJECT_INTO_SET, INJECT_INTO_MAP)
        val ktAnnotationMap = mapOf(
            INJECT_PROVIDES to KT_INJECT_PROVIDES,
            INJECT_INTO_SET to KT_INJECT_INTO_SET,
            INJECT_INTO_MAP to KT_INJECT_INTO_MAP,
        )

        val functions = classDecl.getDeclaredFunctions()
            .filter { fn ->
                fn.annotations.any { ann ->
                    ann.annotationType.resolve().declaration.qualifiedName?.asString() in ourAnnotations
                }
            }
            .map { fn ->
                val params = fn.parameters.map { p ->
                    p.name!!.asString() to renderKSType(p.type.resolve(), imports)
                }
                val returnKSType = fn.returnType!!.resolve()
                val returnType = renderKSType(returnKSType, imports)

                val ourAnnotFqns = fn.annotations
                    .mapNotNull { ann -> ann.annotationType.resolve().declaration.qualifiedName?.asString() }
                    .filter { it in ourAnnotations }
                    .toSet()

                val ktAnnotations = ourAnnotFqns.mapNotNull { ktAnnotationMap[it] }
                    .also { list -> list.forEach { imports.add(it) } }

                val returnFqn = returnKSType.declaration.qualifiedName?.asString()

                // @IntoMap: extract K, V from Pair<K, V> — skip if either has generic args
                var mapKeyFqn: String? = null
                var mapValueFqn: String? = null
                if (INJECT_INTO_MAP in ourAnnotFqns) {
                    val args = returnKSType.arguments
                    if (args.size == 2) {
                        val keyType = args[0].type?.resolve()
                        val valueType = args[1].type?.resolve()
                        if (keyType?.arguments.isNullOrEmpty() && valueType?.arguments.isNullOrEmpty()) {
                            mapKeyFqn = keyType?.declaration?.qualifiedName?.asString()
                            mapValueFqn = valueType?.declaration?.qualifiedName?.asString()
                        }
                    }
                }

                FnInfo(fn.simpleName.asString(), params, returnType, ktAnnotations,
                    fn.isAbstract, ourAnnotFqns, returnFqn, mapKeyFqn, mapValueFqn)
            }
            .toList()

        // Write binding markers for Gradle task
        val writtenProvides = mutableSetOf<String>()
        val writtenSets = mutableSetOf<String>()
        val writtenMaps = mutableSetOf<String>()
        val srcHint = classDecl.simpleName.asString()
        functions.forEach { fn ->
            when {
                INJECT_INTO_SET in fn.ourAnnotFqns ->
                    fn.returnFqn?.let { if (writtenSets.add(it)) writeMarker("set", it, sourceHint = srcHint) }
                INJECT_INTO_MAP in fn.ourAnnotFqns -> {
                    val kFqn = fn.mapKeyFqn; val vFqn = fn.mapValueFqn
                    if (kFqn != null && vFqn != null && writtenMaps.add(vFqn))
                        writeMarker("map", vFqn, kFqn, sourceHint = srcHint)
                }
                else ->
                    fn.returnFqn?.let { if (writtenProvides.add(it)) writeMarker("provide", it, sourceHint = srcHint) }
            }
        }

        val importsStr = imports
            .filterNot { it.matches(Regex("^kotlin\\.[A-Z][^.]+$")) }
            .sorted()
            .joinToString("\n") { "import $it" }

        val functionsStr = functions.joinToString("\n\n") { fn ->
            val annotationsStr = fn.ktAnnotations.joinToString(" ") { "@${it.substringAfterLast(".")}" }
            val paramsStr = fn.params.joinToString(", ") { (name, type) -> "$name: $type" }
            val argsStr = fn.params.joinToString(", ") { (name, _) -> name }
            if (fn.isAbstract) {
                // abstract: override to carry kotlin-inject annotations forward
                "    $annotationsStr\n    override fun ${fn.name}($paramsStr): ${fn.returnType}"
            } else {
                // concrete: add a sibling function with kotlin-inject annotations that calls the original.
                // Avoids overriding so kotlin-inject KSP reads annotations without override-chain ambiguity.
                val bindingName = "${fn.name}Binding"
                "    $annotationsStr\n    fun $bindingName($paramsStr): ${fn.returnType} = ${fn.name}($argsStr)"
            }
        }

        codeGenerator.createNewFile(
            dependencies = Dependencies(false, sourceFile),
            packageName = classPackage,
            fileName = bindingsName,
        ).use { out ->
            out.write(
                """
package $classPackage

$importsStr

interface $bindingsName : $className {
$functionsStr
}
""".trimIndent().toByteArray()
            )
        }

        return bindingsName
    }

    private fun writeMarker(type: String, fqn: String, content: String = "", sourceHint: String = "") {
        try {
            val suffix = if (sourceHint.isNotEmpty()) "__FROM__$sourceHint" else ""
            val subPkg: String
            val objectName: String
            if (type == "map") {
                subPkg = "map.${fqn.substringBeforeLast(".")}"
                objectName = "${fqn.substringAfterLast(".")}${suffix}__MAPKEY__${content.replace(".", "__")}"
            } else {
                subPkg = "$type.${fqn.substringBeforeLast(".")}"
                objectName = "${fqn.substringAfterLast(".")}$suffix"
            }
            val pkg = "com.mintlab.coreinject.generated.markers.$subPkg"
            codeGenerator.createNewFile(Dependencies(false), pkg, objectName).use { out ->
                out.write("package $pkg\ninternal object $objectName\n".toByteArray())
            }
        } catch (_: Exception) {}
    }

    private fun renderKSType(type: KSType, imports: MutableSet<String>): String {
        val declaration = type.declaration
        declaration.qualifiedName?.asString()?.let { imports.add(it) }

        val base = declaration.simpleName.asString()
        val args = type.arguments

        val typeStr = if (args.isEmpty()) {
            base
        } else {
            val rendered = args.joinToString(", ") { arg ->
                when (arg.variance) {
                    Variance.STAR -> "*"
                    Variance.COVARIANT -> "out ${arg.type?.resolve()?.let { renderKSType(it, imports) } ?: "*"}"
                    Variance.CONTRAVARIANT -> "in ${arg.type?.resolve()?.let { renderKSType(it, imports) } ?: "*"}"
                    else -> arg.type?.resolve()?.let { renderKSType(it, imports) } ?: "*"
                }
            }
            "$base<$rendered>"
        }

        return if (type.isMarkedNullable) "$typeStr?" else typeStr
    }
}
