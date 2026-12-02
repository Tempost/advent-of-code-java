package com.advent.puzzles;

public abstract class AbstractPuzzle implements Puzzle, PuzzleFactory {
  protected String puzzle;

  public AbstractPuzzle() {}

  protected AbstractPuzzle(String puzzle) {
    this.puzzle = puzzle;
  }

  @Override
  public int getDay() {
    throw new UnsupportedOperationException("Unimplemented method 'getDay'");
  }

  @Override
  public int getYear() {
    throw new UnsupportedOperationException("Unimplemented method 'getYear'");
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
