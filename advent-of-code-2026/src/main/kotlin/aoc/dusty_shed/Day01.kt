package aoc.dusty_shed

import aoc.utils.ChallengeDay
import java.nio.file.Path
import kotlin.io.path.useLines

class Day01(private val path: Path) : ChallengeDay {

    override fun part1(): Int = solve(compareByDescending { it })
    override fun part2(): Int = solve(compareBy { it })

    private fun solve(comparator: Comparator<Int>): Int = path.useLines { lines ->
        lines.groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedWith { (_, count1), (_, count2) -> comparator.compare(count1, count2) }
            .take(3)
            .fold(1) { acc, (s, _) -> acc * s.toInt() }
    }
}
