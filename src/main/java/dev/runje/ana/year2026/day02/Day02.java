package dev.runje.ana.year2026.day02;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import static dev.runje.ana.Helpers.getPath;

public class Day02 {
  private static final Logger log = Logger.getLogger(Day02.class.getName());
  private static final String COLORS = "roygbv";
  private static final String SORT_ORDER = "rvbgyo";

  static {
    System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
  }

  static void main() {
    String[] directory = MethodHandles.lookup().lookupClass().getPackageName().split("\\.");
    String inputFilePath = getPath("input", directory);
    long result1 = 0;
    long result2 = 0;
    long start = System.nanoTime();

    try (BufferedReader br = new BufferedReader(new FileReader(inputFilePath))) {
      String line;
      while ((line = br.readLine()) != null) {
        char[] chars = line.toCharArray();
        char[] sortedChars = sortColors(chars);
        result1 += calculateDistance(chars);
        result2 += calculateDistance(sortedChars);
      }
    } catch (IOException e) {
      log.log(Level.WARNING, "Unable to read input", e);
      return;
    }

    log.log(Level.INFO, "Result of part 1: {0}", result1);
    log.log(Level.INFO, "Result of part 2: {0}", result2);
    log.log(Level.INFO, "Time: {0} ms", (System.nanoTime() - start) / 1_000_000.0);
  }

  private static char[] sortColors(char[] chars) {
    int[] counts = new int[SORT_ORDER.length()];
    for (char c : chars) {
      int index = SORT_ORDER.indexOf(c);
      if (index < 0) {
        throw new IllegalArgumentException("Unknown color: " + c);
      }
      counts[index]++;
    }

    char[] sortedChars = new char[chars.length];
    int position = 0;
    for (int i = 0; i < SORT_ORDER.length(); i++) {
      for (int j = 0; j < counts[i]; j++) {
        sortedChars[position++] = SORT_ORDER.charAt(i);
      }
    }
    return sortedChars;
  }

  private static long calculateDistance(char[] chars) {
    int n = COLORS.length();
    long distance = 0;
    int current = 0;
    for (char c : chars) {
      int next = COLORS.indexOf(c);
      // Steps forward around the color wheel; landing on the same color is a full turn.
      distance += (next - current + n - 1) % n + 1;
      current = next;
    }
    return distance;
  }
}
