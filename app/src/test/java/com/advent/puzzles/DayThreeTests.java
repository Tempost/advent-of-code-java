package com.advent.puzzles;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class DayThreeTests {
  @Test
  public void testPartOne() throws IOException, InterruptedException {
    DayThree t1 =
        new DayThree(
"""
#...#
.....
.....
.....
#...#
""");
    int result = t1.partOne();
    assertEquals(1, result);

    DayThree t2 =
        new DayThree(
"""
.#..#
.....
.....
.#..#
.....
""");
    result = t2.partOne();
    assertEquals(1, result);

    DayThree t3 =
        new DayThree(
"""
#.###
.##.#
##.##
.#.#.
.##.#
""");
    result = t3.partOne();
    assertEquals(1, result);

    DayThree t4 =
        new DayThree(
"""
#..#
.##.
.##.
#..#
""");
    result = t4.partOne();
    assertEquals(2, result);

    DayThree t5 =
        new DayThree(
"""
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
""");
    result = t5.partOne();
    assertEquals(2, result);
  }

  @Test
  public void testPartTwo() throws IOException, InterruptedException {}
}
