package dev.runje.ana.year2026.day01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import static dev.runje.ana.Helpers.getPath;

public class Day01 {
  private static final Logger log = Logger.getLogger(Day01.class.getName());

  static {
    System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
  }

  static void main() {

    String[] directory = MethodHandles.lookup().lookupClass().getPackageName().split("\\.");
    String inputFilePath = getPath("input", directory);
    int result1 = 0;
    int result2 = 0;
    long start = System.nanoTime();
    HashMap<Integer, Integer> map = new HashMap<>();
    try {
      BufferedReader br = new BufferedReader(new FileReader(inputFilePath));
      for (String line: br.lines().toList()) {
        // add line to map, if line already exists in map, increment its value by 1
        map.put(Integer.parseInt(line), map.getOrDefault(Integer.parseInt(line), 0) + 1);
      }
      // multiply the keys of the first three entries in the map
      result1 = map.entrySet().stream()
          .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
          .limit(3)
          .mapToInt(Map.Entry::getKey)
          .reduce(1, (a, b) -> a * b);
      // multiply the keys of the last three entries in the map
      result2 = map.entrySet().stream()
          .sorted(Map.Entry.comparingByValue())
          .limit(3)
          .mapToInt(Map.Entry::getKey)
          .reduce(1, (a, b) -> a * b);
      br.close();
    } catch (Exception e) {
      log.log(Level.WARNING, e.toString());
    }
    log.log(Level.INFO, "Result of part 1: {0}", result1);
    log.log(Level.INFO, "Result of part 2: {0}", result2);
    log.log(Level.INFO, "Time: {0} ms", (System.nanoTime() - start) / 1_000_000.0);

  }
}
