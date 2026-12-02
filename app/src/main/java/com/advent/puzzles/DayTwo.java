package com.advent.puzzles;

public class DayTwo extends AbstractPuzzle {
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
    return 0;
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
