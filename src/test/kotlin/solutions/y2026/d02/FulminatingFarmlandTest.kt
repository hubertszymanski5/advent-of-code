package solutions.y2026.d02

import cc.hubisoft.solutions.y2026.d02.FulminatingFarmland
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class FulminatingFarmlandTest {

    @ParameterizedTest
    @CsvSource(
        "roygbv, 11",
        "vbgyor, 30",
        "vvvvvv, 35"
    )
    fun `solves part I`(input: String, result: Int) {
        val fulminatingFarmland = FulminatingFarmland(input)

        assertThat(fulminatingFarmland.solvePartI()).isEqualTo(result)
    }

    @ParameterizedTest
    @CsvSource(
        "vrvbvg, 33",
        "groovyyoyo, 55",
        "roygbvroygbvroygbv, 103"
    )
    fun `solves part II`(input: String, result: Int) {
        val fulminatingFarmland = FulminatingFarmland(input)

        assertThat(fulminatingFarmland.solvePartII()).isEqualTo(result)
    }
}