package com.aoc;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Objects.requireNonNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.util.List;

public class Input {

  public static List<String> lines(final Class<?> testClass, final String fileName) {
    final String day = testClass.getPackageName().replaceFirst(".*\\.", "");

    try (var input = testClass.getResourceAsStream("/%s/%s".formatted(day, fileName))) {
      return new BufferedReader(new InputStreamReader(requireNonNull(input), UTF_8))
          .lines()
          .toList();
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }
}
