package cc.hubisoft.runner

import cc.hubisoft.solutions.y2025.provider.Year2025Provider
import cc.hubisoft.solutions.y2026.provider.Year2026Provider

object SolutionProvider {

    private val daySolutionProviders = mapOf(
        2025 to Year2025Provider,
        2026 to Year2026Provider,
    )

    fun findDay(year: Int, day: Int): DaySolution? {
        return daySolutionProviders[year]?.findDay(day)
    }
}