package aoc.dusty_shed

import aoc.util.selectNthWith
import aoc.utils.ChallengeDay
import java.nio.file.Path
import kotlin.io.path.useLines

class Day01(private val path: Path) : ChallengeDay {

    override fun part1(): Int = solve(compareByDescending { it })
    override fun part2(): Int = solveFast(compareBy { it })

    private fun solve(comparator: Comparator<Int>): Int = path.useLines { lines ->
        lines.groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedWith { (_, count1), (_, count2) -> comparator.compare(count1, count2) }
            .take(3)
            .fold(1) { acc, (s, _) -> acc * s.toInt() }
    }

    private fun solveFast(comparator: Comparator<Int>): Int = path.useLines { lines ->
        val entries = lines.groupingBy { it }.eachCount().entries.toMutableList()

        if (entries.size > 3) {
            entries.selectNthWith(2) { (_, c1), (_, c2) -> comparator.compare(c1, c2) }
        }

        entries
            .take(3)
            .fold(1) { acc, (s, _) -> acc * s.toInt() }
    }

}

