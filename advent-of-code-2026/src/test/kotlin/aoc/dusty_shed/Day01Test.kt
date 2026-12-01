package aoc.dusty_shed

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import kotlin.io.path.Path

class Day01Test {

    private companion object {
        private val day01 = Day01(Path("input/day01.txt"))
    }

    @Test
    fun `test part 1`() {
        day01.part1() shouldBe 82169685
    }

    @Test
    fun `test part 2`() {
        day01.part2() shouldBe 201179790
    }
}