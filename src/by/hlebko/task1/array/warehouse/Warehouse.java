package by.hlebko.task1.array.warehouse;

import by.hlebko.task1.array.entity.OperationsOfArray;
import by.hlebko.task1.array.observer.Observer;
import java.util.HashMap;
import java.util.Map;

public class Warehouse implements Observer {
  private static Warehouse instance;
  private final Map<Long, OperationsOfArray> storage = new HashMap<>();

  private Warehouse() {}

  public static Warehouse getInstance() {
    if (instance == null) {
      instance = new Warehouse();
    }
    return instance;
  }

  @Override
  public void update(long id, int[] array) {
    if (array == null || array.length == 0) {
      storage.put(id, new OperationsOfArray(0, 0, 0));
      return;
    }

    int max = array[0];
    int min = array[0];
    int sum = 0;
    for (int val : array) {
      if (val > max) max = val;
      if (val < min) min = val;
      sum += val;
    }
    double avg = (double) sum / array.length;

    storage.put(id, new OperationsOfArray(max, min, sum));
  }

  public OperationsOfArray get(long id) {
    return storage.get(id);
  }
}