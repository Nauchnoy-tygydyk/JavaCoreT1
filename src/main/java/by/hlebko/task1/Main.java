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
      lines.forEach(line -> System.out.println("File: [" + line + "]"));

      for (String line : lines) {
        if (validator.isValid(line)) {
          int[] numbers = parser.parse(line);
          CustomArray customArray = factory.createIntArray(numbers);

          repository.save(customArray);
          System.out.println("Added: " + customArray);
        }
      }

      printAllInfo(repository, warehouse);

      List<CustomArray> all = repository.findAll();
      if (!all.isEmpty()) {
        CustomArray first = all.get(0);
        long id = first.getId();
        System.out.println("\nBefore:    " + first + "  Sum=" + warehouse.get(id).getSum());

        first.setArray(new int[]{10, 10, 10});

        System.out.println("\nAfter: " + first + "  Sum=" + warehouse.get(id).getSum());
      }

      System.out.println("Sort by ID ");
      repository.sort(CustomArrayComparator.byId()).forEach(System.out::println);

      System.out.println("\nSort by amount");
      repository.sort(CustomArrayComparator.byLength()).forEach(System.out::println);


      if (!all.isEmpty()) {
        long targetId = all.get(0).getId();
        System.out.println("Find by ID " + targetId );
        repository.query(new IdSpecification(targetId)).forEach(System.out::println);
      }



      System.out.println("\n Find array from 5 to 25");
      repository.query(new SumSpecification(0, 25)).forEach(arr -> {
        int sum = warehouse.get(arr.getId()).getSum();
        System.out.println(arr + " (Sum: " + sum + ")");
      });

      System.out.println("\n array length");
      repository.query(new LengthSpecification(2)).forEach(System.out::println);

      if (!all.isEmpty()) {
        CustomArray first = all.get(0);
        long id = first.getId();

        System.out.println("before: " + first);
        System.out.println("sum before: " + warehouse.get(id).getSum());

        int indexToChange = 1;
        int newValue = 50;
        System.out.println(" change [" + indexToChange + "] to value " + newValue);

        first.setElement(indexToChange, newValue);

        System.out.println("after: " + first);
        System.out.println("sum after: " + warehouse.get(id).getSum());
      }

      List<CustomArray> allArrays = repository.findAll();

      int indexToRemove = 2;

      if (allArrays.size() > indexToRemove) {
        CustomArray target = allArrays.get(indexToRemove);
        long idToDelete = target.getId();

        System.out.println(" indexdelete with " + indexToRemove + " (ID: " + idToDelete + ")");

        repository.deleteById(idToDelete);

        System.out.println("success.");
        System.out.println("repo size: " + repository.size());
      } else {
        System.out.println("error: in repo less elements " + allArrays.size() + indexToRemove + " or not exist");
      }

    } catch (Exception e) {
      logger.error("Fatal error: ", e);
      System.err.println("Error: " + e.getMessage());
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