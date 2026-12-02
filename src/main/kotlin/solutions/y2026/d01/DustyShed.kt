package cc.hubisoft.solutions.y2026.day01

import cc.hubisoft.runner.DaySolution

class DustyShed(val input: List<String>) : DaySolution {

    private val idsSortedByCount = input.map { it.toInt() }
        .groupBy { it }
        .entries
        .asSequence()
        .map { it.key to it.value.size }
        .sortedByDescending { it.second }
        .map { it.first }
        .toList()

    override fun solvePartI(): Number =
        idsSortedByCount
            .take(3)
            .reduce { acc, i -> acc * i  }

    override fun solvePartII(): Number =
        idsSortedByCount
            .takeLast(3)
            .reduce { acc, i -> acc * i }
}