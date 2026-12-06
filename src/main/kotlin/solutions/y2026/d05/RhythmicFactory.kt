package cc.hubisoft.solutions.y2026.d05

import cc.hubisoft.runner.DaySolution
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.BackspaceButton
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.DigitButton
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.DivideButton
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.MultiplyButton
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.OctButton
import cc.hubisoft.solutions.y2026.d05.RhythmicFactory.Button.ReplaceButton

class RhythmicFactory(input: String) : DaySolution {

    private val buttons = input.split(" ")
        .map { it.toButton() }
        .toSet()

    override fun solvePartI() =
        buttons.asSequence()
            .filter { it is DigitButton || (it is ReplaceButton && it.fromDigit == '0') }
            .flatMap { simulatePress(it, "0", 1) }
            .distinct()
            .sumOf { it.toLong() }

    override fun solvePartII() =
        buttons.asSequence()
            .filter { it is DigitButton || (it is ReplaceButton && it.fromDigit == '0') }
            .flatMap { simulatePressWithFourDigitLimit(it, "0", mutableSetOf()) }
            .distinct()
            .sumOf { it.toLong() }

    private fun simulatePress(button: Button, currentDisplay: String, numberOfPresses: Int): List<String> {
        val newDisplay = button.press(currentDisplay)
        if (numberOfPresses == 3) return listOf(newDisplay)
        return listOf(newDisplay) + buttons
            .flatMap { simulatePress(it, newDisplay, numberOfPresses + 1) }
    }

    private fun simulatePressWithFourDigitLimit(button: Button, currentDisplay: String, memo: MutableSet<String>): List<String> {
        var newDisplay = button.pressEnforcingFourDigitLimit(currentDisplay)
        if (newDisplay.length > 4) newDisplay = currentDisplay
        if (memo.contains(newDisplay)) return emptyList()
        memo.add(newDisplay)
        return listOf(newDisplay) + buttons
            .flatMap { simulatePressWithFourDigitLimit(it, newDisplay, memo) }
    }

    private fun String.toButton() =
        when {
            this == "[oct]" -> OctButton
            this == "[bksp]" -> BackspaceButton
            contains("->") -> ReplaceButton(get(1), get(4))
            startsWith("[*") -> MultiplyButton(get(2).digitToInt())
            startsWith("[/") -> DivideButton(get(2).digitToInt())
            else -> DigitButton(get(1).digitToInt())
        }

    private sealed interface Button {
        fun press(current: String): String

        fun pressEnforcingFourDigitLimit(current: String): String {
            val new = press(current)
            if (new.length > 4) return current
            return new
        }

        data class DigitButton(val number: Int) : Button {
            override fun press(current: String) = when (current) {
                "0" -> "$number"
                else -> current + number
            }
        }

        data class MultiplyButton(val numer: Int) : Button {
            override fun press(current: String) = "${current.toLong() * numer}"
        }

        data class DivideButton(val number: Int) : Button {
            override fun press(current: String) = "${current.toLong() / number}"
        }

        data class ReplaceButton(val fromDigit: Char, val toDigit: Char) : Button {
            override fun press(current: String) =
                current.replace(fromDigit, toDigit)
        }

        object OctButton : Button {
            override fun press(current: String) = current.toLong().toString(8)
        }

        object BackspaceButton : Button {
            override fun press(current: String) = when {
                current.length > 1 -> current.dropLast(1)
                else -> "0"
            }
        }
    }
}