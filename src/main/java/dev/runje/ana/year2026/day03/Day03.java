package dev.runje.ana.year2026.day03;

import org.javatuples.Pair;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static dev.runje.ana.Helpers.getPath;

public class Day03 {
  private static final Logger log = Logger.getLogger(Day03.class.getName());

  static {
    System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
  }

  static void main() {
    String[] directory = MethodHandles.lookup().lookupClass().getPackageName().split("\\.");
    String inputFilePath = getPath("input", directory);
    long result1 = 0;
    long result2 = 0;
    long start = System.nanoTime();
    Pair<Integer, Integer> a;
    Pair<Integer, Integer> b;
    Pair<Integer, Integer> c;
    Pair<Integer, Integer> d;

    try (BufferedReader br = new BufferedReader(new FileReader(inputFilePath))) {
      List<String> lines = new ArrayList<>();
      String line;
      while ((line = br.readLine()) != null) {
        lines.add(line);
      }
      char[][] grid = new char[lines.size()][lines.size()];
      for (int i = 0; i < lines.size(); i++) {
        grid[i] = lines.get(i).toCharArray();
      }
      for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[i].length; j++) {
          if (grid[i][j] == '#') {
            a = new Pair<>(i, j);
            // find the next '#' in the entire grid
            for (int k = i; k < grid.length; k++) {
              for (int l = 0; l < grid[k].length; l++) {
                if (grid[k][l] == '#' && (k != i || l != j)) {
                  b = new Pair<>(k, l);
                  // calculate C and D based on A and B where A and B are the two top corners of a square
                  int dr = b.getValue0() - a.getValue0();
                  int dc = b.getValue1() - a.getValue1();
                  c = new Pair<>(a.getValue0() + dc, a.getValue1() - dr);
                  d = new Pair<>(b.getValue0() + dc, b.getValue1() - dr);
                  // check if C and D are also '#' in the grid
                  // check if C and D are within bounds
                  if (c.getValue0() >= 0 && c.getValue0() < grid.length && c.getValue1() >= 0 && c.getValue1() < grid[c.getValue0()].length &&
                      d.getValue0() >= 0 && d.getValue0() < grid.length && d.getValue1() >= 0 && d.getValue1() < grid[d.getValue0()].length) {
                    if (dc > 0 && grid[c.getValue0()][c.getValue1()] == '#' && grid[d.getValue0()][d.getValue1()] == '#') {
                      result2++;
                    }
                  }
                }
              }
            }
          }
        }
      }
      for (int i = 0; i < grid.length; i++) {
        char[] chars = grid[i];
        for (int j = 0; j < chars.length; j++) {
          if (chars[j] != '#') continue;
          for (int k = j + 1; k < chars.length; k++) {
            int bottom = i + (k - j);
            if (bottom >= grid.length) break;
            if (chars[k] == '#' && grid[bottom][j] == '#' && grid[bottom][k] == '#') {
              result1++;
            }
          }
        }
      }
    } catch (IOException e) {
      log.log(Level.WARNING, "Unable to read input", e);
      return;
    }

    log.log(Level.INFO, "Result of part 1: {0}", result1);
    log.log(Level.INFO, "Result of part 2: {0}", result2);
    log.log(Level.INFO, "Time: {0} ms", (System.nanoTime() - start) / 1_000_000.0);
  }
}
