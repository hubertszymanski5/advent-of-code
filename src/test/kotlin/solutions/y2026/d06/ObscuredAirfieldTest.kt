package solutions.y2026.d06

import cc.hubisoft.solutions.y2026.d06.ObscuredAirfield
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import readTestFile

class ObscuredAirfieldTest {

    private val input = readTestFile(2026, "day06")

    @Test
    fun `solves part I`() {
        val obscuredAirfield = ObscuredAirfield(input)

        assertThat(obscuredAirfield.solvePartI()).isEqualTo(6)
    }

}