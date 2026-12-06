package solutions.y2026.d05

import cc.hubisoft.solutions.y2026.d05.RhythmicFactory
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class RhythmicFactoryTest {

    val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"

    @Test
    fun `solves part I`() {
        val rhythmicFactory = RhythmicFactory(input)

        assertThat(rhythmicFactory.solvePartI()).isEqualTo(4268)
    }

    @Test
    fun `solves part II`() {
        val rhythmicFactory = RhythmicFactory(input)

        assertThat(rhythmicFactory.solvePartII()).isEqualTo(35332647L)
    }
}