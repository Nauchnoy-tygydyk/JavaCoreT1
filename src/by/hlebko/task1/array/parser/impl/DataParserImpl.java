package by.hlebko.task1.array.parser.impl;

import  by.hlebko.task1.array.parser.DataParser;

public class DataParserImpl implements DataParser {

  @Override
  public int[] parse(String line) {
    String cleanLine = line.trim().replaceAll("[,;\\s-]+", " ").trim();
    String[] parts = cleanLine.split("\\s+");

    int[] result = new int[parts.length];
    for (int i = 0; i < parts.length; i++) {
      result[i] = Integer.parseInt(parts[i]);
    }

    return result;
  }
}
