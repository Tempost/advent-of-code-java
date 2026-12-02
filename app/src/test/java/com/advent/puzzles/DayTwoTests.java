package com.advent.puzzles;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import org.junit.jupiter.api.Test;

public class DayTwoTests {
  @Test
  public void testPartOne() throws IOException, InterruptedException {
    DayTwo testOne = new DayTwo("roygbv\n");
    DayTwo testTwo = new DayTwo("vbgyor\n");
    DayTwo testThree = new DayTwo("vvvvvv\n");
    int result = testOne.partOne();
    assertEquals(11, result);

    result = testTwo.partOne();
    assertEquals(30, result);

    result = testThree.partOne();
    assertEquals(35, result);
  }

  @Test
  public void testPartTwo() throws IOException, InterruptedException {
    DayTwo testOne = new DayTwo("vrvbvg\n");
    DayTwo testTwo = new DayTwo("groovyyoyo\n");
    DayTwo testThree = new DayTwo("roygbvroygbvroygbv\n");
    int result = testOne.partTwo();
    assertEquals(33, result);

    result = testTwo.partTwo();
    assertEquals(55, result);

    result = testThree.partTwo();
    assertEquals(103, result);
  }
}
