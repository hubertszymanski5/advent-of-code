package cc.hubisoft.solutions.y2026.d04

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.solutions.y2026.d04.PerilousPier.BarColor.*

class PerilousPier(val input: List<String>) : DaySolution {

    private val barCodes = input.map { it.map { char -> char.asBarColor() } }

    override fun solvePartI() =
        barCodes
            .map { it.dropWhile { color -> color == UNKNOWN } }
            .map { createPrinterProgram(listOf(UNKNOWN), it) }
            .sumOf { it.size }

    override fun solvePartII() =
        barCodes
            .flatten()
            .let { createPrinterProgram(listOf(UNKNOWN), it) }
            .size

    private fun createPrinterProgram(initialProgram: List<BarColor>, barCode: List<BarColor>): List<BarColor> {
        if (initialProgram.size == barCode.size)
            return initialProgram
        val program = initialProgram.toMutableList()
        if (checkPattern(program, barCode)) return program
        return createPrinterProgram(initialProgram + barCode[program.size], barCode)
    }

    private fun checkPattern(program: MutableList<BarColor>, barCode: List<BarColor>): Boolean {
        barCode.mapIndexed { index, color ->
            when {
                color == UNKNOWN -> {}
                program[index % program.size] == color -> {} // all good
                program[index % program.size] == UNKNOWN -> program[index % program.size] = color
                else -> return false
            }
        }
        return true
    }

    private enum class BarColor {
        RED, ORANGE, YELLOW, GREEN, BLUE, VIOLET, UNKNOWN
    }

    private fun Char.asBarColor() = when (this) {
        'r' -> RED
        'o' -> ORANGE
        'y' -> YELLOW
        'g' -> GREEN
        'b' -> BLUE
        'v' -> VIOLET
        '?' -> UNKNOWN
        else -> throw IllegalArgumentException("Unsupported bar color $this")
    }
}