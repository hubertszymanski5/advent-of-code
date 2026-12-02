package cc.hubisoft.solutions.y2026.provider

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.runner.DaySolutionProvider
import cc.hubisoft.solutions.y2026.day01.DustyShed
import cc.hubisoft.utils.readFile

object Year2026Provider : DaySolutionProvider {

    private const val YEAR = 2026

    private val days = mapOf(
        1 to { DustyShed(readFile(YEAR, "day01")) }
    )

    override fun findDay(day: Int): DaySolution? = days[day]?.invoke()
}