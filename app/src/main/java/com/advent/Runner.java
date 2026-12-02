package com.advent;

import com.advent.puzzles.Puzzle;
import com.advent.puzzles.PuzzleFactory;
import java.io.IOException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ServiceLoader;

public class Runner {
  private static final String INPUTS_CACHE = ".inputs/";

  public static void main(String[] args) throws IOException, InterruptedException {
    ServiceLoader<PuzzleFactory> puzzleLoader = ServiceLoader.load(PuzzleFactory.class);
    for (PuzzleFactory pf : puzzleLoader) {
      Puzzle puzzle = pf.create(getPuzzle(pf.getYear(), pf.getDay()));
      System.out.printf("\nDay %s:\n", pf.getDay());

      int result = puzzle.partOne();
      System.out.printf("part one result %s\n", result);

      result = puzzle.partTwo();
      System.out.printf("part two result %s\n", result);
    }
  }

  public static String getPuzzle(int year, int day) throws IOException, InterruptedException {
    Path puzzlePath = Path.of(INPUTS_CACHE + String.format("%s_day_%s.txt", year, day));
    if (Files.exists(puzzlePath)) {
      String input = Files.readString(puzzlePath);
      return input;
    }

    System.out.printf("Fetching puzzle %s day %s \n", year, day);

    HttpClient http =
        HttpClient.newBuilder()
            .cookieHandler(
                new CookieManager(new AdventCookieStore(), CookiePolicy.ACCEPT_ORIGINAL_SERVER))
            .build();
    HttpRequest request =
        HttpRequest.newBuilder(
                URI.create(String.format("https://adventofcode.com/%s/day/%s/input", year, day)))
            .GET()
            .build();

    HttpResponse<String> resp = http.send(request, BodyHandlers.ofString());
    if (!(resp.statusCode() == 200)) {
      System.out.println(resp.body());
      throw new RuntimeException("Failed to fetch input");
    }

    Files.write(puzzlePath, resp.body().getBytes(), StandardOpenOption.CREATE);
    return resp.body();
  }
}
