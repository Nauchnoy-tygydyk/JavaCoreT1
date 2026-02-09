package by.hlebko.task1.array.comparator;

import by.hlebko.task1.array.entity.CustomArray;
import java.util.Comparator;

public class CustomArrayComparator {

  public static Comparator<CustomArray> byId() {
    return new Comparator<CustomArray>() {
      @Override
      public int compare(CustomArray a, CustomArray b) {
        if (a.getId() < b.getId()) {
          return -1;
        }
        if (a.getId() > b.getId()) {
          return 1;
        }
        return 0;
      }
    };
  }

  public static Comparator<CustomArray> byLength() {
    return new Comparator<CustomArray>() {
      @Override
      public int compare(CustomArray a, CustomArray b) {
        if (a.length() < b.length()) {
          return -1;
        }
        if (a.length() > b.length()) {
          return 1;
        }
        return 0;
      }
    };
  }

  public static Comparator<CustomArray> byFirstElement() {
    return new Comparator<CustomArray>() {
      @Override
      public int compare(CustomArray a, CustomArray b) {
        int[] arrA = a.getArray();
        int[] arrB = b.getArray();

        if (arrA.length == 0 && arrB.length == 0) {
          return 0;
        }
        if (arrA.length == 0) {
          return -1;
        }
        if (arrB.length == 0) {
          return 1;
        }

        if (arrA[0] < arrB[0]) {
          return -1;
        }
        if (arrA[0] > arrB[0]) {
          return 1;
        }
        return 0;
      }
    };
  }
}