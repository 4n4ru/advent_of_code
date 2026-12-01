package dev.runje.ana.year2025.day01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import static dev.runje.ana.Helpers.getPath;

public class Day01 {
  private static final Logger log = Logger.getLogger(Day01.class.getName());

  public static void main(String[] args) {
    String[] directory = MethodHandles.lookup().lookupClass().getPackageName().split("\\.");
    String inputFilePath = getPath("input", directory);
//        String inputFilePath = getPath("example", directory);
    int result1 = 0;
    int result2 = 0;
    int dial = 50;
    char dirrection;
    int steps;
    try {
      BufferedReader br = new BufferedReader(new FileReader(inputFilePath));
      for (String line: br.lines().toList()) {
        // code here
        dirrection = line.charAt(0);
        steps = Integer.parseInt(line.substring(1));
        while (steps > 100) {
          result2 ++;
          steps -= 100;
        }
        if (dirrection == 'L') {
          dial -= steps%100;
        } else if (dirrection == 'R') {
          dial += steps%100;
        }
        if (dial > 99) {
          dial -= 100;
          result2++;
        } else if (dial < 0) {
          dial += 100;
          result2++;
        }
        System.out.println(dial);
        if (dial == 0) {
          result1++;
        }
      }
    } catch (Exception e) {
      log.log(Level.WARNING, e.toString());
    }
    System.out.printf("Result of part 1: %d\n", result1);
    System.out.printf("Result of part 2: %d\n", result2);

  }
}
