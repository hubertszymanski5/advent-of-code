package cc.hubisoft.solutions.y2026.d02

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.BLUE
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.GREEN
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.ORANGE
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.RED
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.VIOLET
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland.WayPoint.YELLOW

class FulminatingFarmland(input: String) : DaySolution {

    private val program = input.trim()
        .map { it.asWayPoint() }

    override fun solvePartI() = program.totalDistance()

    override fun solvePartII() = reprogram(program).totalDistance()

    private fun List<WayPoint>.totalDistance() =
        (listOf(RED) + this) // start on RED
            .zipWithNext(WayPoint::distanceTo)
            .sum()

    private fun reprogram(program: List<WayPoint>) =
        program.sortedByDescending { it.position }

    private enum class WayPoint(val position: Int) {
        ORANGE(1),
        YELLOW(2),
        GREEN(3),
        BLUE(4),
        VIOLET(5),
        RED(6);

        fun distanceTo(other: WayPoint) =
            when {
                this.position == other.position -> 6
                other.position > this.position -> other.position - this.position
                else -> 6 + other.position - this.position
            }
    }

    private fun Char.asWayPoint() =
        when (this) {
            'o' -> ORANGE
            'y' -> YELLOW
            'g' -> GREEN
            'b' -> BLUE
            'v' -> VIOLET
            'r' -> RED
            else -> throw IllegalArgumentException("$this is unsupported")
        }
}