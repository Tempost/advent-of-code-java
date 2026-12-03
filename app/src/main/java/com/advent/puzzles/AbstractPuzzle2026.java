package com.advent.puzzles;

public abstract class AbstractPuzzle2026 implements Puzzle, PuzzleFactory {
  protected String puzzle;

  public AbstractPuzzle2026() {}

  protected AbstractPuzzle2026(String puzzle) {
    this.puzzle = puzzle;
  }

  @Override
  public int getDay() {
    throw new UnsupportedOperationException("Unimplemented method 'getDay'");
  }

  @Override
  public int getYear() {
    return 2026;
  }

  @Override
  public int partOne() {
    return 0;
  }

  @Override
  public int partTwo() {
    return 0;
  }
}
