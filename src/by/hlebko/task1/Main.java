package by.hlebko.task1;

import by.hlebko.task1.array.comparator.CustomArrayComparator;
import by.hlebko.task1.array.entity.CustomArray;
import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.factory.FactoryArray;
import by.hlebko.task1.array.factory.impl.FactoryArrayImpl;
import by.hlebko.task1.array.parser.DataParser;
import by.hlebko.task1.array.parser.impl.DataParserImpl;
import by.hlebko.task1.array.reader.Reader;
import by.hlebko.task1.array.reader.impl.ReaderImpl;
import by.hlebko.task1.array.repository.impl.RepositoryImpl;
import by.hlebko.task1.array.validator.Validator;
import by.hlebko.task1.array.validator.impl.ValidatorImpl;
import by.hlebko.task1.array.warehouse.Warehouse;
import by.hlebko.task1.array.specification.impl.IdSpecification;
import by.hlebko.task1.array.specification.impl.SumSpecification;
import by.hlebko.task1.array.specification.impl.LengthSpecification;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Main {
  private static final Logger logger = LogManager.getLogger(Main.class);
  private static final String DATA_FILE = "Numbers.txt";

  public static void main(String[] args) {
    try {
      Reader reader = new ReaderImpl();
      Validator validator = new ValidatorImpl();
      DataParser parser = new DataParserImpl();
      FactoryArray factory = new FactoryArrayImpl();

      RepositoryImpl repository = RepositoryImpl.getInstance();
      Warehouse warehouse = Warehouse.getInstance();

      List<String> lines = reader.readAllLines(DATA_FILE);
      lines.forEach(line -> System.out.println("Файл: [" + line + "]"));

      for (String line : lines) {
        if (validator.isValid(line)) {
          int[] numbers = parser.parse(line);
          CustomArray customArray = factory.createIntArray(numbers);

          repository.save(customArray);
          System.out.println("Добавлен: " + customArray);
        }
      }

      printAllInfo(repository, warehouse);

      List<CustomArray> all = repository.findAll();
      if (!all.isEmpty()) {
        CustomArray first = all.get(0);
        long id = first.getId();
        System.out.println("\nДо изменения:    " + first + " | Sum=" + warehouse.get(id).getSum());

        first.setArray(new int[]{10, 10, 10});

        System.out.println("\nПосле изменения: " + first + " | Sum=" + warehouse.get(id).getSum());
      }

      System.out.println("Сортировка по ID ");
      repository.sort(CustomArrayComparator.byId()).forEach(System.out::println);

      System.out.println("\nСортировка по количеству элементов");
      repository.sort(CustomArrayComparator.byLength()).forEach(System.out::println);


      if (!all.isEmpty()) {
        long targetId = all.get(0).getId();
        System.out.println(" Поиск ID " + targetId );
        repository.query(new IdSpecification(targetId)).forEach(System.out::println);
      }

      System.out.println("\n Поиск массивов с суммой от 0 до 25");
      repository.query(new SumSpecification(0, 25)).forEach(arr -> {
        int sum = warehouse.get(arr.getId()).getSum();
        System.out.println(arr + " (Сумма: " + sum + ")");
      });

      System.out.println("\n Поиск массивов длиной 2");
      repository.query(new LengthSpecification(2)).forEach(System.out::println);

    } catch (Exception e) {
      logger.error("Критическая ошибка: ", e);
      System.err.println("Ошибка: " + e.getMessage());
    }
  }

  private static void printAllInfo(RepositoryImpl repository, Warehouse warehouse) {
    for (CustomArray arr : repository.findAll()) {
      OperationsOfArray stats = warehouse.get(arr.getId());
      System.out.println(arr);
      if (stats != null) {
        System.out.printf("Max=%d, Min=%d, Sum=%d\n",
                stats.getMax(), stats.getMin(), stats.getSum());
      }
    }
  }
}