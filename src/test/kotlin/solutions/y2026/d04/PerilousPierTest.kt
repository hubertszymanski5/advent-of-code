package solutions.y2026.d04

import cc.hubisoft.solutions.y2026.d04.PerilousPier
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import readTestFile

class PerilousPierTest {

    @Test
    fun `solves part I`() {
        val perilousPier = PerilousPier(readTestFile(2026, "day04"))

        assertThat(perilousPier.solvePartI()).isEqualTo(16)
    }

    @Test
    fun `solves part II`() {
        val perilousPier = PerilousPier(readTestFile(2026, "day04-2"))

        assertThat(perilousPier.solvePartII()).isEqualTo(16)
    }

    @ParameterizedTest
    @CsvSource(
        "rgbrgbrgbr, 3",
        "?rv, 2",
        "o??v???y, 5",
        "??bg?v??, 4",
        "??b?????, 1",
        "???, 1",
        "?????????????????, 1",
        "??go, 2",
        "bv???b, 3",
        "gyv??b, 6",
        "ogo?????, 2",
        "g????oo, 4",
        "yy, 1",
        "?r?ry?, 2",
        "?g?y?, 3",
        "g??y?vo?, 4"
    )
    fun `solves each barcode separately`(barCode: String, result: Int) {
        val perilousPier = PerilousPier(listOf(barCode))

        assertThat(perilousPier.solvePartI()).isEqualTo(result)
    }
}