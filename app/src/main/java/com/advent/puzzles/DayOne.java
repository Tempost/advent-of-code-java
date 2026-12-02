package com.advent.puzzles;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.stream.Collectors;

public class DayOne extends AbstractPuzzle {
  public DayOne() {}

  protected DayOne(String puzzle) {
    super(puzzle);
  }

  @Override
  public Puzzle create(String puzzle) {
    return new DayOne(puzzle);
  }

  public int getDay() {
    return 1;
  }

  public int getYear() {
    return 2026;
  }

  @Override
  public int partOne() {
    List<Integer> nums =
        Arrays.asList(puzzle.split("\n")).stream()
            .map(s -> Integer.parseInt(s))
            .collect(Collectors.toList());

    Map<Integer, Integer> common = new HashMap<>();
    for (Integer num : nums) {
      common.merge(num, 1, (v, v1) -> v + v1);
    }

    // get highest, second highest, third highest?
    Queue<Integer> gizmos =
        new PriorityQueue<>((item, item1) -> common.get(item) - common.get(item1));

    for (int num : common.keySet()) {
      gizmos.add(num);
      if (gizmos.size() > 3) {
        gizmos.poll();
      }
    }

    int result = gizmos.stream().reduce((n1, n2) -> n1 * n2).get();

    return result;
  }

  @Override
  public int partTwo() {
    List<Integer> nums =
        Arrays.asList(puzzle.split("\n")).stream()
            .map(s -> Integer.parseInt(s))
            .collect(Collectors.toList());

    Map<Integer, Integer> common = new HashMap<>();
    for (Integer num : nums) {
      common.merge(num, 1, (v, v1) -> v + v1);
    }

    // get highest, second highest, third highest?
    Queue<Integer> gizmos =
        new PriorityQueue<>((item, item1) -> common.get(item1) - common.get(item));

    for (int num : common.keySet()) {
      gizmos.add(num);
      if (gizmos.size() > 3) {
        gizmos.poll();
      }
    }

    int result = gizmos.stream().reduce((n1, n2) -> n1 * n2).get();

    return result;
  }
}
