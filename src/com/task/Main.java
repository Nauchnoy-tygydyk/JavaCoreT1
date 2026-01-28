package com.task;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.task.array.entity.CustomArray;
import com.task.array.entity.OperationsOfArray;
import com.task.array.service.SortService;
import com.task.array.service.impl.SortServiceImpl;
import com.task.array.service.ActionService;
import com.task.array.service.impl.ActionServiceImpl;
import com.task.array.factory.FactoryArray; 
import com.task.array.factory.impl.FactoryArrayImpl;
import com.task.array.validator.Validator;
import com.task.array.validator.impl.ValidatorImpl;
import com.task.array.parser.DataParser;
import com.task.array.parser.impl.DataParserImpl;

public class Main {
  private static final Logger logger = LogManager.getLogger(Main.class);
  private static final Path DATA_FILE = Paths.get("data/Numbers.txt");

  private static final Validator validator = new ValidatorImpl();
  private static final DataParser parser = new DataParserImpl();

  public static void main(String[] args) {
    try {
      logger.info("Программа запущена в {}", LocalTime.now());
      logger.info("Чтение данных из файла: {}", DATA_FILE);

      List<String> lines = Files.readAllLines(DATA_FILE, StandardCharsets.UTF_8);
      logger.info("Прочитано строк: {}", lines.size());

      for (int i = 0; i < lines.size(); i++) {
        logger.info("Строка [{}]: '{}'", i + 1, lines.get(i));
      }

      FactoryArray factory = new FactoryArrayImpl();
      ActionService actionService = new ActionServiceImpl();
      SortService sortService = new SortServiceImpl();

      List<Integer> allValidNumbers = new ArrayList<>();

      for (int i = 0; i < lines.size(); i++) {
        String line = lines.get(i);

        logger.info("Обрабатываем строку {}: '{}'", i + 1, line);

        if (validator.isValid(line)) {
          int[] numbers = parser.parse(line);
          for (int num : numbers) {
            allValidNumbers.add(num);
          }
        } else {
          extractValidNumbers(line, allValidNumbers, i + 1);
        }
      }

      int[] combinedArray = allValidNumbers.stream().mapToInt(Integer::intValue).toArray();
      CustomArray singleArray = factory.createIntArray(combinedArray);


      printArray(singleArray);

      OperationsOfArray stats = actionService.calculate(singleArray);
      System.out.println("   max: " + stats.getMax());
      System.out.println("   min: " + stats.getMin());
      System.out.println("   sum: " + stats.getSum());

      System.out.println("   Quicksort:");
      CustomArray arrayQuick = factory.createIntArray(singleArray.getArray());
      sortService.quickSort(arrayQuick);
      printArray(arrayQuick);

      System.out.println("   Bubble sort:");
      CustomArray arrayBubble = factory.createIntArray(singleArray.getArray());
      sortService.bubleSort(arrayBubble);
      printArray(arrayBubble);

      System.out.println();

      logger.info("Программа завершена успешно в {}", LocalTime.now());

    } catch (Exception e) {
      logger.error("Критическая ошибка: {}", e.getMessage(), e);
      System.err.println(" Ошибка: " + e.getMessage());
    }
  }

  private static void extractValidNumbers(String line, List<Integer> allValidNumbers, int lineNumber) {
    try {
      String cleanLine = line.trim().replaceAll("[^0-9\\s-]", " ").trim();
      String[] parts = cleanLine.split("\\s+");

      for (String part : parts) {
        if (!part.isEmpty()) {
          try {
            int number = Integer.parseInt(part);
            allValidNumbers.add(number);
            logger.info("    Извлечено число из строки {}: {}", lineNumber, number);
          } catch (NumberFormatException e) {
            logger.debug("  Пропуск невалидного: '{}'", part);
          }
        }
      }
    } catch (Exception e) {
      logger.warn("    Не удалось извлечь числа из строки {}", lineNumber);
    }
  }

  private static String printSimpleArray(int[] data) {
    if (data == null) return "null";
    StringBuilder sb = new StringBuilder("[");
    for (int i = 0; i < data.length; i++) {
      sb.append(data[i]);
      if (i < data.length - 1) sb.append(", ");
    }
    sb.append("]");
    return sb.toString();
  }

  private static void printArray(CustomArray array) {
    int[] data = array.getArray();
    System.out.printf("Array [%d]: %s%n", data.length, printSimpleArray(data));
  }
}
