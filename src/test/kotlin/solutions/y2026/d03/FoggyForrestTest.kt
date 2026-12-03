package solutions.y2026.d03

import cc.hubisoft.solutions.y2026.d03.FoggyForrest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class FoggyForrestTest {


    @ParameterizedTest
    @MethodSource("firstPartExamples")
    fun `solves part I`(input: String, result: Int) {
        val foggyForrest = FoggyForrest(input.split("\n"))

        assertThat(foggyForrest.solvePartI()).isEqualTo(result)
    }

    @ParameterizedTest
    @MethodSource("secondPartExamples")
    fun `solves part II`(input: String, result: Int) {
        val foggyForrest = FoggyForrest(input.split("\n"))

        assertThat(foggyForrest.solvePartII()).isEqualTo(result)
    }

    companion object {
        @JvmStatic
        fun firstPartExamples() =
            Stream.of(
                arguments(
                    """
                    #...#
                    .....
                    .....
                    .....
                    #...#
                """.trimIndent(), 1
                ),
                arguments(
                    """
                    .#..#
                    .....
                    .....
                    .#..#
                    .....
                """.trimIndent(), 1
                ),
                arguments(
                    """
                    .....
                    .....
                    .##..
                    .##..
                    .....
                """.trimIndent(), 1
                ),
                arguments(
                    """
                    #.###
                    .##.#
                    ##.##
                    .#.#.
                    .##.#
                """.trimIndent(), 1
                ),
                arguments(
                    """
                    #..#
                    .##.
                    .##.
                    #..#
                """.trimIndent(), 2
                ),
                arguments(
                    """
                    #...#
                    .....
                    ..#.#
                    .....
                    #.#.#
                """.trimIndent(), 2
                ),
                arguments(
                    """
                    #...#..
                    .......
                    ..#...#
                    .......
                    #...#..
                    .......
                    ..#...#
                """.trimIndent(), 2
                ),
                arguments(
                    """
                    .##..
                    .##.#
                    .....
                    #.##.
                    ..##.
                """.trimIndent(), 2
                ),
                arguments(
                    """
                    #.#.#
                    .....
                    #.#.#
                    .....
                    #.#.#
                """.trimIndent(), 5
                ),
                arguments(
                    """
                    #####
                    #####
                    #####
                    #####
                    #####
                """.trimIndent(), 30
                ),
            )

        @JvmStatic
        fun secondPartExamples() =
            Stream.of(
                arguments(
                    """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent(), 1
                ),
                arguments(
                    """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent(), 1
                ),
                arguments(
                    """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent(), 1
                ),
                arguments(
                    """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent(), 1
                ),
                arguments(
                    """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent(), 6
                ),
                arguments(
                    """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """.trimIndent(), 6
                ),
                arguments(
                    """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent(), 5
                ),
                arguments(
                    """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent(), 196
                ),
            )
    }
}
