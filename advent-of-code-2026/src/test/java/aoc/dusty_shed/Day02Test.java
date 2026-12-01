package aoc.dusty_shed;

import org.hzt.utils.io.FileX;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day02Test {

    private static final Day02 day02 = new Day02(
            FileX.of(Path.of("input/day02.txt")).useLines(s -> s.toList())
    );

    @Test
    void testPart1() {
        assertEquals(0, day02.part1());
    }

    @Test
    void testPart2() {
        assertEquals(0, day02.part2());
    }

}