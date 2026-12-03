package com.advent.puzzles;

public class DayThree extends AbstractPuzzle2026 {
  public DayThree() {}

  public DayThree(String puzzle) {
    super(puzzle);
  }

  @Override
  public int getDay() {
    return 3;
  }

  @Override
  public Puzzle create(String puzzle) {
    return new DayThree(puzzle);
  }

  @Override
  public int partOne() {
    String[] plots = this.puzzle.split("\n");
    int sideLength = 0;
    int squares = 0;

    for (int j = 0; j < plots.length - 1; j++) {
      String plot = plots[j];

      for (int i = 0; i < plot.length(); i++) {
        if (plot.charAt(i) != '#') {
          continue;
        }

        for (int k = i + 1; k < plot.length(); k++) {
          if (plot.charAt(k) != '#') {
            continue;
          }

          sideLength = k - i;
          if (j + sideLength >= plots.length) {
            continue;
          }

          char point1 = plots[j + sideLength].charAt(i);
          char point2 = plots[j + sideLength].charAt(k);
          if (point1 == '#' && point2 == '#') {
            squares += 1;
          }
        }
      }
    }

    return squares;
  }

  @Override
  public int partTwo() {
    return 0;
  }
}
