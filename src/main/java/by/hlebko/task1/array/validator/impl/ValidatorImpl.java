package by.hlebko.task1.array.validator.impl;

import by.hlebko.task1.array.validator.Validator;
import java.util.regex.Pattern;

public class ValidatorImpl implements Validator {
  private static final Pattern NUMBER_PATTERN = Pattern.compile("^-?\\d+$");

  private static final Pattern VALID_LINE_PATTERN = Pattern.compile("^[\\s,;\\-\\d]+$");

  @Override
  public boolean isValid(String line) {
    if (line == null || line.trim().isEmpty()) {
      return false;
    }

    if (!VALID_LINE_PATTERN.matcher(line.trim()).matches()) {
      return false;
    }

    String cleanLine = line.trim().replaceAll("[,;\\s]+", " ").trim();
    String[] parts = cleanLine.split("\\s+");

    for (String part : parts) {
      if (part.isEmpty() || !NUMBER_PATTERN.matcher(part).matches()) {
        return false;
      }
    }

    return parts.length > 0;
  }
}