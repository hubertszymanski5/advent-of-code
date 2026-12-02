package solutions.y2026.d01

import cc.hubisoft.solutions.y2026.day01.DustyShed
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import readTestFile

class DustyShedTest {

    private val input = readTestFile(2026, "day01")

    @Test
    fun `solves part I`() {
        val dustyShed = DustyShed(input)

        assertThat(dustyShed.solvePartI()).isEqualTo(186276)
    }

    @Test
    fun `solves part II`() {
        val dustyShed = DustyShed(input)

        assertThat(dustyShed.solvePartII()).isEqualTo(193050)
    }

}