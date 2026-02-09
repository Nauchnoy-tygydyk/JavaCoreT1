package by.hlebko.task1.array.reader.impl;

import by.hlebko.task1.array.reader.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ReaderImpl implements Reader {

  @Override
  public List<String> readAllLines(String fileName) {
    try {
      Path dataFile = Paths.get("data/" + fileName);
      return Files.readAllLines(dataFile, StandardCharsets.UTF_8);
    } catch (Exception e) {
      throw new RuntimeException("Ошибка чтения файла: " + fileName, e);
    }
  }
}
