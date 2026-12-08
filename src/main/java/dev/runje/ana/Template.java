package dev.runje.ana;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import java.util.logging.Logger;

import static dev.runje.ana.Helpers.getPath;

public class Template {
  private static final Logger log = Logger.getLogger(Template.class.getName());

  static {
    System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
  }

  static void main() {
    String[] directory = MethodHandles.lookup().lookupClass().getPackageName().split("\\.");
    String inputFilePath = getPath("input", directory);
//    String inputFilePath = getPath("example", directory);
    long result1 = 0;
    long result2 = 0;
    long start = System.nanoTime();

    try (BufferedReader br = new BufferedReader(new FileReader(inputFilePath))) {
      String line;
      while ((line = br.readLine()) != null) {
        // code here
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
