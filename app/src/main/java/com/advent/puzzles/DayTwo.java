package com.advent.puzzles;

public class DayTwo extends AbstractPuzzle {
  private static final String WAYPOINTS = "roygbv";

  public DayTwo() {}

  protected DayTwo(String puzzle) {
    super(puzzle);
  }

  @Override
  public Puzzle create(String puzzle) {
    return new DayTwo(puzzle);
  }

  @Override
  public int partOne() {
    int pos = 0;
    int distance = 0;
    int length = WAYPOINTS.length();

    for (int c : puzzle.trim().chars().toArray()) {
      do {
        pos = (1 + pos) % length;
        distance += 1;
      } while (WAYPOINTS.charAt(pos) != c);
    }

    return distance;
  }

  @Override
  public int partTwo() {
    return 0;
  }

  @Override
  public int getDay() {
    return 2;
  }

  public int getYear() {
    return 2026;
  }
}
