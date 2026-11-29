package dev.shipit.demo

enum class DepKind {
    API,
    IMPLEMENTATION,
}

data class Edge(
    val from: String,
    val to: String,
    val kind: DepKind,
)

/**
 * A copy of the Gradle project graph declared in the build files.
 * It answers one question: after a public API change in a module,
 * which modules have that module on their compile classpath?
 */
class ModuleGraph(
    val modules: List<String>,
    val edges: List<Edge>,
) {

    fun dependenciesOf(module: String): List<Edge> {
        return edges.filter { edge -> edge.from == module }
    }

    // Direct dependencies, plus everything they re-export with api.
    fun compileClasspath(module: String): Set<String> {
        val visible = mutableSetOf<String>()
        val pending = ArrayDeque<String>()
        dependenciesOf(module).forEach { edge ->
            pending.addLast(edge.to)
        }
        while (pending.isNotEmpty()) {
            val next = pending.removeFirst()
            if (visible.add(next)) {
                dependenciesOf(next)
                    .filter { edge -> edge.kind == DepKind.API }
                    .forEach { edge -> pending.addLast(edge.to) }
            }
        }
        return visible
    }

    fun recompiledAfterChangeTo(changed: String): List<String> {
        return modules.filter { module ->
            module == changed || changed in compileClasspath(module)
        }
    }
}
