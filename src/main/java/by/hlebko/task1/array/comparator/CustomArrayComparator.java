package by.hlebko.task1.array.comparator;

import by.hlebko.task1.array.entity.CustomArray;
import java.util.Comparator;

public class CustomArrayComparator {
  public static Comparator<CustomArray> byId() {
    return Comparator.comparingLong(CustomArray::getId);
  }

  public static Comparator<CustomArray> byLength() {
    return Comparator.comparingInt(CustomArray::length);
  }

  public static Comparator<CustomArray> byFirstElement() {
    return (a, b) -> {
      int[] arrA = a.getArray();
      int[] arrB = b.getArray();
      if (arrA.length == 0 && arrB.length == 0) return 0;
      if (arrA.length == 0) return -1;
      if (arrB.length == 0) return 1;
      return Integer.compare(arrA[0], arrB[0]);
    };
  }
}