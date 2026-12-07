package cc.hubisoft.solutions.y2026.provider

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.runner.DaySolutionProvider
import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland
import cc.hubisoft.solutions.y2026.d03.FoggyForrest
import cc.hubisoft.solutions.y2026.d04.PerilousPier
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory
import cc.hubisoft.solutions.y2026.d06.ObscuredAirfield
import cc.hubisoft.solutions.y2026.day01.DustyShed
import cc.hubisoft.utils.readFile

object Year2026Provider : DaySolutionProvider {

    private const val YEAR = 2026

    private val days = mapOf(
        1 to { DustyShed(readFile(YEAR, "day01")) },
        2 to { FulminatingFarmland(readFile(YEAR, "day02").first()) },
        3 to { FoggyForrest(readFile(YEAR, "day03")) },
        4 to { PerilousPier(readFile(YEAR, "day04")) },
        5 to { RhythmicFactory(readFile(YEAR, "day05").first()) },
        6 to { ObscuredAirfield(readFile(YEAR, "day06")) },
    )

    override fun findDay(day: Int): DaySolution? = days[day]?.invoke()
}