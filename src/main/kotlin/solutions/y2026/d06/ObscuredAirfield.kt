package cc.hubisoft.solutions.y2026.d06

import cc.hubisoft.runner.DaySolution

class ObscuredAirfield(val input: List<String>) : DaySolution {

    private val graph = input
        .map { it.split("-")
            .let { line -> line.first().toInt() to line.last().split(",").map { it.toInt() } } }
        .fold(mutableMapOf<Int, Set<Int>>()) { graph, it ->
            graph.addNodes(it.first, it.second)
            graph
        }

    override fun solvePartI() = graph.toMutableMap()
        .findMiddle()

    override fun solvePartII() = 0

    private fun MutableMap<Int, Set<Int>>.findMiddle() : Int {
        if (isEmpty()) throw IllegalArgumentException("Grid is empty or does not have single middle node")
        if (this.size == 1) return keys.first()
        // drop corners and sides
        this.filter { it.value.size != 4 } // only middles have 4 nodes
            .forEach { node, paths ->
                remove(node)
                paths.forEach { path ->
                    if (containsKey(path)) this[path] = this[path]!!.filter { it != node }.toSet()
                    // else ignored removed nodes
                }
            }
        return this.findMiddle()
    }

    private fun MutableMap<Int, Set<Int>>.addNodes(key: Int, pathsTo: List<Int>) {
        this[key] = pathsTo.toSet() + (this[key]?: setOf())
        pathsTo.forEach { this[it] = setOf(key) + (this[it]?: setOf()) }
    }
}