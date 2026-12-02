package com.advent.puzzles;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class DayOneTests {
  @Test
  public void testPartOne() throws IOException, InterruptedException {
    DayOne dayOne =
        new DayOne(
"""
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""");
    int result = dayOne.partOne();

    assertEquals(186276, result);
  }

  @Test
  public void testPartTwo() throws IOException, InterruptedException {
    DayOne dayOne =
        new DayOne(
"""
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""");
    int result = dayOne.partTwo();

    assertEquals(193050, result);
  }
}
