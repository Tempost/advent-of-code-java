package com.advent.puzzles;

public interface PuzzleFactory {

  public int getDay();

  public int getYear();

  public Puzzle create(String puzzle);
}
