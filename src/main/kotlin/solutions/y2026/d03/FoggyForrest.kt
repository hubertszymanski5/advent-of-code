package cc.hubisoft.solutions.y2026.d03

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.solutions.y2026.d03.FoggyForrest.Element.GROUND
import cc.hubisoft.solutions.y2026.d03.FoggyForrest.Element.TREE
import cc.hubisoft.utils.IntVector
import cc.hubisoft.utils.Map2D
import kotlin.math.min

class FoggyForrest(val input: List<String>) : DaySolution {

    private val treeMap = Map2D(input.map { it.map { it.toElement() } })
    private val treeCoords = treeMap.allCoordinates()
        .filter { treeMap.get(it) == TREE }

    override fun solvePartI() =
        treeCoords
            .flatMap { tree -> diagonalTrees(tree).map { tree to it } }
            .count { checkForNonrotatedSquare(it.first, it.second) }

    override fun solvePartII() =
        treeCoords
            .flatMap { tree -> potentialFirstQuadricSideTrees(tree).map { tree to it } }
            .count { checkForSquare(it.first, it.second) }

    private fun diagonalTrees(treePosition: IntVector) =
        (1 until min(treeMap.xSize, treeMap.ySize))
            .map { IntVector(it, it) + treePosition }
            .filter { treeMap.get(it) == TREE }

    private fun potentialFirstQuadricSideTrees(treePosition: IntVector) =
        treeCoords.filter { treePosition.x < it.x && treePosition.y <= it.y }

    private fun checkForNonrotatedSquare(tree: IntVector, diagTree: IntVector) =
        treeMap.get(diagTree.x to tree.y) == TREE
                && treeMap.get(tree.x to diagTree.y) == TREE

    private fun checkForSquare(tree: IntVector, otherTree: IntVector): Boolean {
        val delta = (otherTree - tree).let { IntVector(-it.y, it.x) }
        return treeMap.get(tree + delta) == TREE
                && treeMap.get(otherTree + delta) == TREE
    }

    private enum class Element {
        TREE,
        GROUND;
    }

    private fun Char.toElement() = when (this) {
        '.' -> GROUND
        '#' -> TREE
        else -> throw IllegalArgumentException("$this is not supported")
    }
}
