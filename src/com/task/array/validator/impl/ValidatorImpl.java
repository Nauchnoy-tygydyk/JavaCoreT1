package com.task.array.validator.impl;

import com.task.array.validator.Validator;
import java.util.regex.Pattern;

public class ValidatorImpl implements Validator {
  private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d+");
  private static final Pattern VALID_LINE_PATTERN = Pattern.compile("^[\\s,;\\-\\d]+$");

  @Override
  public boolean isValid(String line) {
    if (line == null || line.trim().isEmpty()) {
      return false;
    }

    // Проверяем, что строка содержит ТОЛЬКО цифры + разделители
    if (!VALID_LINE_PATTERN.matcher(line.trim()).matches()) {
      return false;
    }

    // Парсим по разделителям и проверяем каждую часть
    String[] parts = line.trim().replaceAll("[,;\\s-]+", " ").split("\\s+");

    for (String part : parts) {
      if (part.isEmpty() || !NUMBER_PATTERN.matcher(part).matches()) {
        return false;
      }
    }

    return parts.length > 0;
  }
}
