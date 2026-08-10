package com.mintlab.inject.gradle

import java.util.zip.ZipFile

/** compiler(KSP)가 생성한 마커 object 클래스가 담기는 패키지 경로 */
internal const val MARKER_PREFIX = "com/mintlab/coreinject/generated/markers/"

internal class MarkerScanResult {
    val vmModules = mutableSetOf<String>()
    val modules = mutableSetOf<String>()
    val provides = mutableSetOf<String>()
    val sets = mutableSetOf<String>()
    val maps = mutableSetOf<Pair<String, String>>() // valueFqn to keyFqn
}

/** jar 안의 마커 클래스(`markers/{type}/{fqn path}__FROM__{Module}.class`)를 스캔한다. */
internal fun scanMarkers(jars: Iterable<java.io.File>): MarkerScanResult {
    val result = MarkerScanResult()
    jars.forEach { file ->
        if (!file.exists() || !file.isFile) return@forEach
        try {
            ZipFile(file).use { zip ->
                zip.entries().asSequence().forEach { entry ->
                    if (entry.isDirectory) return@forEach
                    val name = entry.name
                    if (!name.startsWith(MARKER_PREFIX) || !name.endsWith(".class")) return@forEach
                    if (name.contains("$")) return@forEach
                    val stripped = name.removePrefix(MARKER_PREFIX).removeSuffix(".class")
                    when {
                        stripped.startsWith("vm/") ->
                            result.vmModules.add(stripped.removePrefix("vm/").replace("/", "."))
                        stripped.startsWith("mod/") ->
                            result.modules.add(stripped.removePrefix("mod/").replace("/", "."))
                        stripped.startsWith("provide/") ->
                            result.provides.add(fqnFromMarkerPath(stripped.removePrefix("provide/")))
                        stripped.startsWith("set/") ->
                            result.sets.add(fqnFromMarkerPath(stripped.removePrefix("set/")))
                        stripped.startsWith("map/") -> {
                            val raw = stripped.removePrefix("map/")
                            val slashIdx = raw.lastIndexOf('/')
                            if (slashIdx < 0) return@forEach
                            val classNamePart = raw.substring(slashIdx + 1)
                            val mapkeyIdx = classNamePart.indexOf("__MAPKEY__")
                            if (mapkeyIdx < 0) return@forEach
                            val valueSimple = classNamePart.substring(0, mapkeyIdx).substringBefore("__FROM__")
                            val valueFqn = "${raw.substring(0, slashIdx).replace("/", ".")}.$valueSimple"
                            val keyFqn = classNamePart.substring(mapkeyIdx + "__MAPKEY__".length).replace("__", ".")
                            result.maps.add(valueFqn to keyFqn)
                        }
                    }
                }
            }
        } catch (_: Exception) {}
    }
    return result
}

private fun fqnFromMarkerPath(raw: String): String {
    val slashIdx = raw.lastIndexOf('/')
    return if (slashIdx < 0) {
        raw.substringBefore("__FROM__")
    } else {
        val pkgPath = raw.substring(0, slashIdx).replace("/", ".")
        val simpleName = raw.substring(slashIdx + 1).substringBefore("__FROM__")
        "$pkgPath.$simpleName"
    }
}
